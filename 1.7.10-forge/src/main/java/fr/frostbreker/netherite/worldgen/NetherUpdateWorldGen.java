package fr.frostbreker.netherite.worldgen;

import cpw.mods.fml.common.IWorldGenerator;
import fr.frostbreker.netherite.init.ModBlocks;
import fr.frostbreker.netherite.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenMinable;

import java.util.Random;

/**
 * 1.7.10 NetherUpdate WorldGen — full parity with 1.12.2:
 * - Guaranteed Ancient Debris veins (Y=8..22 & Y=23..119) + Nether Gold Ore + Blackstone
 * - Expansive 2D Nether biome regions (Crimson Forest, Warped Forest, Soul Sand Valley, Basalt Deltas)
 * - Overworld Ruined Portals + Nether Bastion Remnant outposts with loot chests
 */
public class NetherUpdateWorldGen implements IWorldGenerator {
    public static final int REGION_WASTES = 0;
    public static final int REGION_CRIMSON = 1;
    public static final int REGION_WARPED = 2;
    public static final int REGION_SOUL_VALLEY = 3;
    public static final int REGION_BASALT_DELTAS = 4;

    private final WorldGenMinable netherGold = new WorldGenMinable(ModBlocks.NETHER_GOLD_ORE, 10, Blocks.netherrack);
    private final WorldGenMinable blackstone = new WorldGenMinable(ModBlocks.BLACKSTONE, 28, Blocks.netherrack);

    public static int getNetherRegion(long seed, int blockX, int blockZ) {
        double scale = 0.011D;
        double n1 = Math.sin(blockX * scale + (seed & 0xFF) * 0.13) * Math.cos(blockZ * scale + ((seed >> 8) & 0xFF) * 0.17);
        double n2 = Math.cos((blockX + blockZ) * scale * 0.7 + ((seed >> 16) & 0xFF) * 0.11);
        double v = n1 * 0.65 + n2 * 0.35;
        if (v < -0.35) return REGION_CRIMSON;
        if (v < -0.05) return REGION_WARPED;
        if (v < 0.25) return REGION_WASTES;
        if (v < 0.55) return REGION_SOUL_VALLEY;
        return REGION_BASALT_DELTAS;
    }

    /**
     * Vanilla 1.16 no_surface_ore feature: rand(size + 1) attempts, each offset by
     * round((nextFloat - nextFloat) * min(attempt, 7)), only replacing Nether base stone not touching air.
     */
    private static void generateAncientDebrisVein(World world, Random rand, int x, int y, int z, int size) {
        int attempts = rand.nextInt(size + 1);
        for (int j = 0; j < attempts; j++) {
            int d = Math.min(j, 7);
            int px = x + Math.round((rand.nextFloat() - rand.nextFloat()) * d);
            int py = y + Math.round((rand.nextFloat() - rand.nextFloat()) * d);
            int pz = z + Math.round((rand.nextFloat() - rand.nextFloat()) * d);
            Block b = world.getBlock(px, py, pz);
            if ((b == Blocks.netherrack || b == ModBlocks.BASALT || b == ModBlocks.BLACKSTONE) && !isFacingAir(world, px, py, pz)) {
                world.setBlock(px, py, pz, ModBlocks.ANCIENT_DEBRIS, 0, 2);
            }
        }
    }

    private static boolean isFacingAir(World w, int x, int y, int z) {
        return w.isAirBlock(x + 1, y, z) || w.isAirBlock(x - 1, y, z) || w.isAirBlock(x, y + 1, z)
                || w.isAirBlock(x, y - 1, z) || w.isAirBlock(x, y, z + 1) || w.isAirBlock(x, y, z - 1);
    }

    @Override
    public void generate(Random rand, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        int bx = chunkX * 16;
        int bz = chunkZ * 16;

        if (world.provider.dimensionId == 0) {
            if (rand.nextInt(140) == 0) {
                int px = bx + 6;
                int pz = bz + 6;
                int py = world.getHeightValue(px, pz);
                if (py > 60 && py < 120) {
                    generateRuinedPortal(world, rand, px, py, pz);
                }
            }
            return;
        }
        if (world.provider.dimensionId != -1) return;
        long seed = world.getSeed();

        // 1. Guaranteed Ancient Debris veins + Nether Gold Ore + Blackstone
        // Vanilla 1.16.5: ore_debris_large (size 3, Y 8-23), ore_debris_small (size 2, Y 8-119),
        // ore_gold_nether (10 veins of size 10, Y 10-107)
        generateAncientDebrisVein(world, rand, bx + rand.nextInt(16), 8 + rand.nextInt(16), bz + rand.nextInt(16), 3);
        generateAncientDebrisVein(world, rand, bx + rand.nextInt(16), 8 + rand.nextInt(112), bz + rand.nextInt(16), 2);
        for (int i = 0; i < 10; i++) {
            netherGold.generate(world, rand, bx + rand.nextInt(16), 10 + rand.nextInt(98), bz + rand.nextInt(16));
        }
        blackstone.generate(world, rand, bx + rand.nextInt(16), 5 + rand.nextInt(60), bz + rand.nextInt(16));

        // 2. Full Nether Biome Regions
        int centerRegion = getNetherRegion(seed, bx + 8, bz + 8);
        if (centerRegion != REGION_WASTES) {
            for (int dx = 0; dx < 16; dx++) {
                for (int dz = 0; dz < 16; dz++) {
                    int wx = bx + dx;
                    int wz = bz + dz;
                    int region = getNetherRegion(seed, wx, wz);
                    if (region == REGION_WASTES) continue;

                    for (int y = 31; y < 118; y++) {
                        if (world.getBlock(wx, y, wz) != Blocks.netherrack) continue;
                        if (!world.isAirBlock(wx, y + 1, wz)) continue;

                        if (region == REGION_CRIMSON) {
                            world.setBlock(wx, y, wz, ModBlocks.CRIMSON_NYLIUM, 0, 2);
                            if (rand.nextInt(7) == 0) {
                                Block flora = rand.nextInt(4) == 0 ? ModBlocks.CRIMSON_FUNGUS : ModBlocks.CRIMSON_ROOTS;
                                world.setBlock(wx, y + 1, wz, flora, 0, 2);
                            }
                        } else if (region == REGION_WARPED) {
                            world.setBlock(wx, y, wz, ModBlocks.WARPED_NYLIUM, 0, 2);
                            if (rand.nextInt(6) == 0) {
                                int r = rand.nextInt(6);
                                Block flora = r == 0 ? ModBlocks.WARPED_FUNGUS
                                        : (r == 1 ? ModBlocks.TWISTING_VINES
                                        : (r <= 3 ? ModBlocks.WARPED_ROOTS : ModBlocks.NETHER_SPROUTS));
                                world.setBlock(wx, y + 1, wz, flora, 0, 2);
                                if (flora == ModBlocks.TWISTING_VINES) {
                                    int vh = 1 + rand.nextInt(4);
                                    for (int k = 1; k <= vh && world.isAirBlock(wx, y + 1 + k, wz); k++) {
                                        world.setBlock(wx, y + 1 + k, wz, ModBlocks.TWISTING_VINES, 0, 2);
                                    }
                                }
                            }
                        } else if (region == REGION_SOUL_VALLEY) {
                            Block soil = rand.nextBoolean() ? ModBlocks.SOUL_SOIL : Blocks.soul_sand;
                            world.setBlock(wx, y, wz, soil, 0, 2);
                            if (world.getBlock(wx, y - 1, wz) == Blocks.netherrack) {
                                world.setBlock(wx, y - 1, wz, ModBlocks.SOUL_SOIL, 0, 2);
                            }
                        } else if (region == REGION_BASALT_DELTAS) {
                            Block stone = rand.nextInt(3) == 0 ? ModBlocks.BLACKSTONE : ModBlocks.BASALT;
                            world.setBlock(wx, y, wz, stone, 0, 2);
                            if (rand.nextInt(14) == 0) {
                                int h = 2 + rand.nextInt(5);
                                for (int k = 1; k <= h && world.isAirBlock(wx, y + k, wz); k++) {
                                    world.setBlock(wx, y + k, wz, ModBlocks.BASALT, 0, 2);
                                }
                            }
                        }
                    }
                }
            }
        }

        // 3. Huge Fungi in Crimson & Warped Forests
        if (centerRegion == REGION_CRIMSON || centerRegion == REGION_WARPED) {
            boolean warped = (centerRegion == REGION_WARPED);
            Block nylium = warped ? ModBlocks.WARPED_NYLIUM : ModBlocks.CRIMSON_NYLIUM;
            Block stem = warped ? ModBlocks.WARPED_STEM : ModBlocks.CRIMSON_STEM;
            Block wart = warped ? ModBlocks.WARPED_WART_BLOCK : ModBlocks.NETHER_WART_BLOCK;

            int trees = 3 + rand.nextInt(3);
            for (int t = 0; t < trees; t++) {
                int tx = bx + 2 + rand.nextInt(12);
                int tz = bz + 2 + rand.nextInt(12);
                for (int y = 32; y < 112; y++) {
                    if (world.getBlock(tx, y, tz) == nylium && world.isAirBlock(tx, y + 1, tz)) {
                        generateHugeFungus(world, rand, tx, y + 1, tz, stem, wart);
                        break;
                    }
                }
            }
        }

        // 4. Bastion Remnant Outpost
        if (rand.nextInt(95) == 0) {
            int cx = bx + 4;
            int cz = bz + 4;
            for (int y = 34; y < 85; y++) {
                if (world.getBlock(cx, y, cz).isOpaqueCube() && world.isAirBlock(cx, y + 1, cz) && world.isAirBlock(cx, y + 4, cz)) {
                    generateBastionOutpost(world, rand, cx, y, cz);
                    break;
                }
            }
        }

        // 5. Nether Ruined Portals (vanilla 1.16 spawns ruined portals in both Overworld and Nether)
        if (rand.nextInt(120) == 0) {
            int px = bx + 6;
            int pz = bz + 6;
            for (int y = 32; y < 100; y++) {
                if (world.getBlock(px, y, pz).isOpaqueCube() && world.isAirBlock(px, y + 1, pz) && world.isAirBlock(px, y + 4, pz)) {
                    generateRuinedPortal(world, rand, px, y + 1, pz);
                    break;
                }
            }
        }
    }

    private static void generateHugeFungus(World world, Random rand, int x, int y, int z, Block stem, Block wart) {
        int height = 5 + rand.nextInt(5);
        for (int h = 0; h < height; h++) {
            world.setBlock(x, y + h, z, stem, 0, 2);
        }
        for (int dy = height - 3; dy <= height; dy++) {
            int rad = (dy == height) ? 1 : 2;
            for (int dx = -rad; dx <= rad; dx++) {
                for (int dz = -rad; dz <= rad; dz++) {
                    if (Math.abs(dx) == rad && Math.abs(dz) == rad && rand.nextBoolean()) continue;
                    if (world.isAirBlock(x + dx, y + dy, z + dz)) {
                        Block cap = (dy == height - 2 && rand.nextInt(10) == 0) ? ModBlocks.SHROOMLIGHT : wart;
                        world.setBlock(x + dx, y + dy, z + dz, cap, 0, 2);
                    }
                }
            }
        }
    }

    private static void generateRuinedPortal(World world, Random rand, int ox, int oy, int oz) {
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (rand.nextInt(3) != 0) world.setBlock(ox + dx, oy - 1, oz + dz, Blocks.netherrack, 0, 2);
            }
        }
        for (int dx = -1; dx <= 2; dx++) {
            Block b = rand.nextInt(4) == 0 ? ModBlocks.CRYING_OBSIDIAN : Blocks.obsidian;
            world.setBlock(ox + dx, oy, oz, b, 0, 2);
        }
        for (int dy = 1; dy <= 4; dy++) {
            world.setBlock(ox - 1, oy + dy, oz, rand.nextInt(4) == 0 ? ModBlocks.CRYING_OBSIDIAN : Blocks.obsidian, 0, 2);
            if (dy <= 3) world.setBlock(ox + 2, oy + dy, oz, rand.nextInt(4) == 0 ? ModBlocks.CRYING_OBSIDIAN : Blocks.obsidian, 0, 2);
        }
        world.setBlock(ox, oy + 4, oz, Blocks.obsidian, 0, 2);
        world.setBlock(ox + 1, oy, oz + 1, Blocks.gold_block, 0, 2);

        world.setBlock(ox - 1, oy, oz + 1, Blocks.chest, 0, 2);
        TileEntity te = world.getTileEntity(ox - 1, oy, oz + 1);
        if (te instanceof TileEntityChest) {
            TileEntityChest chest = (TileEntityChest) te;
            chest.setInventorySlotContents(0, new ItemStack(Items.gold_nugget, 4 + rand.nextInt(10)));
            chest.setInventorySlotContents(2, new ItemStack(Blocks.obsidian, 1 + rand.nextInt(3)));
            chest.setInventorySlotContents(4, new ItemStack(Items.flint_and_steel, 1));
            chest.setInventorySlotContents(6, new ItemStack(Items.golden_apple, 1));
            if (rand.nextInt(3) == 0) chest.setInventorySlotContents(8, new ItemStack(ModItems.NETHERITE_SCRAP, 1));
        }
    }

    private static void generateBastionOutpost(World world, Random rand, int ox, int oy, int oz) {
        for (int dx = 0; dx < 7; dx++) {
            for (int dz = 0; dz < 7; dz++) {
                world.setBlock(ox + dx, oy, oz + dz, ModBlocks.POLISHED_BLACKSTONE_BRICKS, 0, 2);
                for (int dy = 1; dy <= 5; dy++) {
                    boolean wall = (dx == 0 || dx == 6 || dz == 0 || dz == 6);
                    boolean door = (dx == 3 && dz == 0 && dy <= 2);
                    if (wall && !door) {
                        Block wb = (rand.nextInt(8) == 0) ? ModBlocks.GILDED_BLACKSTONE
                                : (rand.nextInt(4) == 0 ? ModBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS : ModBlocks.POLISHED_BLACKSTONE_BRICKS);
                        world.setBlock(ox + dx, oy + dy, oz + dz, wb, 0, 2);
                    } else if (dy < 5) {
                        world.setBlockToAir(ox + dx, oy + dy, oz + dz);
                    } else {
                        world.setBlock(ox + dx, oy + dy, oz + dz, ModBlocks.BLACKSTONE, 0, 2);
                    }
                }
            }
        }
        world.setBlock(ox + 3, oy + 1, oz + 5, Blocks.gold_block, 0, 2);
        world.setBlock(ox + 3, oy + 2, oz + 5, Blocks.chest, 0, 2);
        TileEntity te = world.getTileEntity(ox + 3, oy + 2, oz + 5);
        if (te instanceof TileEntityChest) {
            TileEntityChest chest = (TileEntityChest) te;
            chest.setInventorySlotContents(0, new ItemStack(Items.gold_ingot, 3 + rand.nextInt(6)));
            chest.setInventorySlotContents(2, new ItemStack(ModBlocks.ANCIENT_DEBRIS, 1 + rand.nextInt(2)));
            chest.setInventorySlotContents(4, new ItemStack(ModBlocks.CRYING_OBSIDIAN, 2 + rand.nextInt(4)));
            if (rand.nextInt(2) == 0) chest.setInventorySlotContents(6, new ItemStack(ModItems.MUSIC_DISC_PIGSTEP, 1));
            if (rand.nextInt(3) == 0) chest.setInventorySlotContents(8, new ItemStack(ModItems.NETHERITE_INGOT, 1));
        }

        fr.frostbreker.netherite.entity.Entities116.PiglinBrute brute = new fr.frostbreker.netherite.entity.Entities116.PiglinBrute(world);
        brute.setPosition(ox + 3.5, oy + 1.0, oz + 3.5);
        world.spawnEntityInWorld(brute);
        fr.frostbreker.netherite.entity.Entities116.Piglin piglin = new fr.frostbreker.netherite.entity.Entities116.Piglin(world);
        piglin.setPosition(ox + 2.0, oy + 1.0, oz + 2.5);
        world.spawnEntityInWorld(piglin);
    }
}
