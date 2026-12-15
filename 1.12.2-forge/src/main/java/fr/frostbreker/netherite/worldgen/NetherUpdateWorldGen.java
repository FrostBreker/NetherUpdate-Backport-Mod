package fr.frostbreker.netherite.worldgen;

import fr.frostbreker.netherite.block.BlockNetherPlant;
import fr.frostbreker.netherite.entity.EntityPiglin;
import fr.frostbreker.netherite.entity.EntityPiglinBrute;
import fr.frostbreker.netherite.init.ModBlocks;
import fr.frostbreker.netherite.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.state.pattern.BlockMatcher;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;

import java.util.Random;

/**
 * Generates authentic 1.16 Nether regions (Crimson Forest, Warped Forest, Soul Sand Valley,
 * Basalt Deltas, and Nether Wastes) using smooth 2D regional noise, plus Ancient Debris & Nether Gold Ore.
 */
public class NetherUpdateWorldGen implements IWorldGenerator {
    public static final int REGION_WASTES = 0;
    public static final int REGION_CRIMSON = 1;
    public static final int REGION_WARPED = 2;
    public static final int REGION_SOUL_VALLEY = 3;
    public static final int REGION_BASALT_DELTAS = 4;

    private final WorldGenMinable netherGold = new WorldGenMinable(ModBlocks.NETHER_GOLD_ORE.getDefaultState(), 10, BlockMatcher.forBlock(Blocks.NETHERRACK));
    private final WorldGenMinable blackstone = new WorldGenMinable(ModBlocks.BLACKSTONE.getDefaultState(), 28, BlockMatcher.forBlock(Blocks.NETHERRACK));

    /**
     * Vanilla 1.16 no_surface_ore feature: rand(size + 1) attempts, each offset by
     * round((nextFloat - nextFloat) * min(attempt, 7)), only replacing Nether base stone
     * that is not touching air.
     */
    private static void generateAncientDebrisVein(World world, Random rand, BlockPos origin, int size) {
        int attempts = rand.nextInt(size + 1);
        for (int j = 0; j < attempts; j++) {
            int d = Math.min(j, 7);
            BlockPos p = origin.add(Math.round((rand.nextFloat() - rand.nextFloat()) * d),
                    Math.round((rand.nextFloat() - rand.nextFloat()) * d),
                    Math.round((rand.nextFloat() - rand.nextFloat()) * d));
            Block b = world.getBlockState(p).getBlock();
            if ((b == Blocks.NETHERRACK || b == ModBlocks.BASALT || b == ModBlocks.BLACKSTONE) && !isFacingAir(world, p)) {
                world.setBlockState(p, ModBlocks.ANCIENT_DEBRIS.getDefaultState(), 2);
            }
        }
    }

    private static boolean isFacingAir(World world, BlockPos pos) {
        for (net.minecraft.util.EnumFacing f : net.minecraft.util.EnumFacing.values()) {
            if (world.isAirBlock(pos.offset(f))) return true;
        }
        return false;
    }

    /**
     * Smooth deterministic 2D region selector (~5x5 chunks = 80x80 blocks per biome region).
     */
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

    @Override
    public void generate(Random rand, int chunkX, int chunkZ, World world, IChunkGenerator gen, IChunkProvider prov) {
        int bx = chunkX * 16;
        int bz = chunkZ * 16;
        if (world.provider.getDimension() == 0) {
            // Overworld Ruined Portals (rare surface structure with Obsidian, Crying Obsidian, Gold Block & chest)
            if (rand.nextInt(140) == 0) {
                int px = bx + 6;
                int pz = bz + 6;
                int py = world.getHeight(px, pz);
                if (py > 60 && py < 120) {
                    generateRuinedPortal(world, rand, new BlockPos(px, py, pz));
                }
            }
            return;
        }
        if (world.provider.getDimension() != -1) return;
        long seed = world.getSeed();

        // 1. Ores (vanilla 1.16.5): ore_debris_large (size 3, Y 8-23), ore_debris_small (size 2, Y 8-119),
        //    ore_gold_nether (10 veins of size 10, Y 10-107)
        generateAncientDebrisVein(world, rand, new BlockPos(bx + rand.nextInt(16), 8 + rand.nextInt(16), bz + rand.nextInt(16)), 3);
        generateAncientDebrisVein(world, rand, new BlockPos(bx + rand.nextInt(16), 8 + rand.nextInt(112), bz + rand.nextInt(16)), 2);
        for (int i = 0; i < 10; i++) {
            netherGold.generate(world, rand, new BlockPos(bx + rand.nextInt(16), 10 + rand.nextInt(98), bz + rand.nextInt(16)));
        }
        blackstone.generate(world, rand, new BlockPos(bx + rand.nextInt(16), 5 + rand.nextInt(60), bz + rand.nextInt(16)));

        // 2. Full Nether Biome Surface Painting
        int centerRegion = getNetherRegion(seed, bx + 8, bz + 8);
        if (centerRegion == REGION_WASTES) return;

        for (int dx = 0; dx < 16; dx++) {
            for (int dz = 0; dz < 16; dz++) {
                int wx = bx + dx;
                int wz = bz + dz;
                int region = getNetherRegion(seed, wx, wz);
                if (region == REGION_WASTES) continue;

                for (int y = 31; y < 118; y++) {
                    BlockPos pos = new BlockPos(wx, y, wz);
                    Block b = world.getBlockState(pos).getBlock();
                    if (b != Blocks.NETHERRACK) continue;
                    if (!world.isAirBlock(pos.up())) continue;

                    if (region == REGION_CRIMSON) {
                        world.setBlockState(pos, ModBlocks.CRIMSON_NYLIUM.getDefaultState(), 2);
                        if (rand.nextInt(7) == 0) {
                            Block flora = rand.nextInt(4) == 0 ? ModBlocks.CRIMSON_FUNGUS : ModBlocks.CRIMSON_ROOTS;
                            world.setBlockState(pos.up(), flora.getDefaultState(), 2);
                        }
                    } else if (region == REGION_WARPED) {
                        world.setBlockState(pos, ModBlocks.WARPED_NYLIUM.getDefaultState(), 2);
                        if (rand.nextInt(6) == 0) {
                            int r = rand.nextInt(6);
                            Block flora = r == 0 ? ModBlocks.WARPED_FUNGUS
                                    : (r == 1 ? ModBlocks.TWISTING_VINES
                                    : (r <= 3 ? ModBlocks.WARPED_ROOTS : ModBlocks.NETHER_SPROUTS));
                            world.setBlockState(pos.up(), flora.getDefaultState(), 2);
                            if (flora == ModBlocks.TWISTING_VINES) {
                                int vh = 1 + rand.nextInt(4);
                                for (int k = 1; k <= vh && world.isAirBlock(pos.up(1 + k)); k++) {
                                    world.setBlockState(pos.up(1 + k), ModBlocks.TWISTING_VINES.getDefaultState(), 2);
                                }
                            }
                        }
                    } else if (region == REGION_SOUL_VALLEY) {
                        Block soil = rand.nextBoolean() ? ModBlocks.SOUL_SOIL : Blocks.SOUL_SAND;
                        world.setBlockState(pos, soil.getDefaultState(), 2);
                        if (world.getBlockState(pos.down()).getBlock() == Blocks.NETHERRACK) {
                            world.setBlockState(pos.down(), ModBlocks.SOUL_SOIL.getDefaultState(), 2);
                        }
                    } else if (region == REGION_BASALT_DELTAS) {
                        Block stone = rand.nextInt(3) == 0 ? ModBlocks.BLACKSTONE : ModBlocks.BASALT;
                        world.setBlockState(pos, stone.getDefaultState(), 2);
                        if (rand.nextInt(14) == 0) {
                            int h = 2 + rand.nextInt(5);
                            for (int k = 1; k <= h && world.isAirBlock(pos.up(k)); k++) {
                                world.setBlockState(pos.up(k), ModBlocks.BASALT.getDefaultState(), 2);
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
            Block wart = warped ? ModBlocks.WARPED_WART_BLOCK : Blocks.NETHER_WART_BLOCK;

            int trees = 3 + rand.nextInt(3);
            for (int t = 0; t < trees; t++) {
                int tx = bx + 2 + rand.nextInt(12);
                int tz = bz + 2 + rand.nextInt(12);
                for (int y = 32; y < 112; y++) {
                    BlockPos p = new BlockPos(tx, y, tz);
                    if (world.getBlockState(p).getBlock() == nylium && world.isAirBlock(p.up())) {
                        BlockNetherPlant.generateHugeFungus(world, rand, p.up(), stem, wart);
                        break;
                    }
                }
            }
        }

        // 4. Bastion Remnant outpost (rare Blackstone fortress with Gilded Blackstone, Piglin Brutes & treasure chest!)
        if (rand.nextInt(95) == 0) {
            int cx = bx + 4;
            int cz = bz + 4;
            for (int y = 34; y < 85; y++) {
                BlockPos base = new BlockPos(cx, y, cz);
                if (world.getBlockState(base).isFullCube() && world.isAirBlock(base.up()) && world.isAirBlock(base.up(4))) {
                    generateBastionOutpost(world, rand, base);
                    break;
                }
            }
        }

        // 5. Nether Ruined Portals (vanilla 1.16 spawns ruined portals in both Overworld and Nether)
        if (rand.nextInt(120) == 0) {
            int px = bx + 6;
            int pz = bz + 6;
            for (int y = 32; y < 100; y++) {
                BlockPos base = new BlockPos(px, y, pz);
                if (world.getBlockState(base).isFullCube() && world.isAirBlock(base.up()) && world.isAirBlock(base.up(4))) {
                    generateRuinedPortal(world, rand, base.up());
                    break;
                }
            }
        }
    }

    private static void generateRuinedPortal(World world, Random rand, BlockPos origin) {
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (rand.nextInt(3) != 0) {
                    world.setBlockState(origin.add(dx, -1, dz), Blocks.NETHERRACK.getDefaultState(), 2);
                }
            }
        }
        for (int dx = -1; dx <= 2; dx++) {
            Block b = rand.nextInt(4) == 0 ? ModBlocks.CRYING_OBSIDIAN : Blocks.OBSIDIAN;
            world.setBlockState(origin.add(dx, 0, 0), b.getDefaultState(), 2);
        }
        for (int dy = 1; dy <= 4; dy++) {
            world.setBlockState(origin.add(-1, dy, 0), (rand.nextInt(4) == 0 ? ModBlocks.CRYING_OBSIDIAN : Blocks.OBSIDIAN).getDefaultState(), 2);
            if (dy <= 3) {
                world.setBlockState(origin.add(2, dy, 0), (rand.nextInt(4) == 0 ? ModBlocks.CRYING_OBSIDIAN : Blocks.OBSIDIAN).getDefaultState(), 2);
            }
        }
        world.setBlockState(origin.add(0, 4, 0), Blocks.OBSIDIAN.getDefaultState(), 2);
        world.setBlockState(origin.add(1, 0, 1), Blocks.GOLD_BLOCK.getDefaultState(), 2);

        BlockPos chestPos = origin.add(-1, 0, 1);
        world.setBlockState(chestPos, Blocks.CHEST.getDefaultState(), 2);
        TileEntity te = world.getTileEntity(chestPos);
        if (te instanceof TileEntityChest) {
            TileEntityChest chest = (TileEntityChest) te;
            chest.setInventorySlotContents(0, new ItemStack(Items.GOLD_NUGGET, 4 + rand.nextInt(10)));
            chest.setInventorySlotContents(2, new ItemStack(Blocks.OBSIDIAN, 1 + rand.nextInt(3)));
            chest.setInventorySlotContents(4, new ItemStack(Items.FLINT_AND_STEEL, 1));
            chest.setInventorySlotContents(6, new ItemStack(Items.GOLDEN_APPLE, 1));
            if (rand.nextInt(3) == 0) chest.setInventorySlotContents(8, new ItemStack(ModItems.NETHERITE_SCRAP, 1));
        }
    }

    private static void generateBastionOutpost(World world, Random rand, BlockPos origin) {
        // 7x6x7 Blackstone & Polished Blackstone Bricks bastion chamber
        for (int dx = 0; dx < 7; dx++) {
            for (int dz = 0; dz < 7; dz++) {
                world.setBlockState(origin.add(dx, 0, dz), ModBlocks.POLISHED_BLACKSTONE_BRICKS.getDefaultState(), 2);
                for (int dy = 1; dy <= 5; dy++) {
                    boolean wall = (dx == 0 || dx == 6 || dz == 0 || dz == 6);
                    boolean door = (dx == 3 && dz == 0 && dy <= 2);
                    if (wall && !door) {
                        Block wb = (rand.nextInt(8) == 0) ? ModBlocks.GILDED_BLACKSTONE
                                : (rand.nextInt(4) == 0 ? ModBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS : ModBlocks.POLISHED_BLACKSTONE_BRICKS);
                        world.setBlockState(origin.add(dx, dy, dz), wb.getDefaultState(), 2);
                    } else if (dy < 5) {
                        world.setBlockToAir(origin.add(dx, dy, dz));
                    } else {
                        world.setBlockState(origin.add(dx, dy, dz), ModBlocks.BLACKSTONE.getDefaultState(), 2);
                    }
                }
            }
        }
        world.setBlockState(origin.add(3, 1, 5), Blocks.GOLD_BLOCK.getDefaultState(), 2);
        BlockPos chestPos = origin.add(3, 2, 5);
        world.setBlockState(chestPos, Blocks.CHEST.getDefaultState(), 2);
        TileEntity te = world.getTileEntity(chestPos);
        if (te instanceof TileEntityChest) {
            TileEntityChest chest = (TileEntityChest) te;
            chest.setInventorySlotContents(0, new ItemStack(Items.GOLD_INGOT, 3 + rand.nextInt(6)));
            chest.setInventorySlotContents(2, new ItemStack(ModBlocks.ANCIENT_DEBRIS, 1 + rand.nextInt(2)));
            chest.setInventorySlotContents(4, new ItemStack(ModBlocks.CRYING_OBSIDIAN, 2 + rand.nextInt(4)));
            if (rand.nextInt(2) == 0) chest.setInventorySlotContents(6, new ItemStack(ModItems.MUSIC_DISC_PIGSTEP, 1));
            if (rand.nextInt(3) == 0) chest.setInventorySlotContents(8, new ItemStack(ModItems.NETHERITE_INGOT, 1));
        }

        EntityPiglinBrute brute = new EntityPiglinBrute(world);
        brute.setPosition(origin.getX() + 3.5, origin.getY() + 1.0, origin.getZ() + 3.5);
        world.spawnEntity(brute);
        EntityPiglin piglin = new EntityPiglin(world);
        piglin.setPosition(origin.getX() + 2.0, origin.getY() + 1.0, origin.getZ() + 2.5);
        world.spawnEntity(piglin);
    }
}
