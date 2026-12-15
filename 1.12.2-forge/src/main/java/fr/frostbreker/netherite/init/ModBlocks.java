package fr.frostbreker.netherite.init;

import fr.frostbreker.netherite.NetherUpdateMod;
import fr.frostbreker.netherite.block.BlockNetherPlant;
import fr.frostbreker.netherite.block.BlockPillar116;
import fr.frostbreker.netherite.block.BlockSimple116;
import fr.frostbreker.netherite.block.BlockStairs116;
import fr.frostbreker.netherite.block.BlockWall116;
import fr.frostbreker.netherite.block.SpecialBlocks116;
import fr.frostbreker.netherite.block.WoodBlockHelpers;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = NetherUpdateMod.MOD_ID)
public final class ModBlocks {
    public static final List<Block> ALL_BLOCKS = new ArrayList<>();
    public static final List<Block> DOOR_BLOCKS = new ArrayList<>();

    // Netherite
    public static final Block ANCIENT_DEBRIS = add(new BlockSimple116("ancient_debris", Material.IRON, SoundType.STONE, 30.0F, 1200.0F, "pickaxe", 3, 0.0F));
    public static final Block NETHERITE_BLOCK = add(new BlockSimple116("netherite_block", Material.IRON, SoundType.METAL, 50.0F, 1200.0F, "pickaxe", 3, 0.0F));

    // Crimson & Warped Nylium, Wart & Flora
    public static final Block CRIMSON_NYLIUM = add(new SpecialBlocks116.Nylium("crimson_nylium", false));
    public static final Block WARPED_NYLIUM = add(new SpecialBlocks116.Nylium("warped_nylium", true));
    public static final Block WARPED_WART_BLOCK = add(new BlockSimple116("warped_wart_block", Material.GRASS, SoundType.PLANT, 1.0F, 1.0F));
    public static final Block SHROOMLIGHT = add(new BlockSimple116("shroomlight", Material.GRASS, SoundType.PLANT, 1.0F, 1.0F, null, -1, 1.0F));
    public static final Block CRIMSON_FUNGUS = add(new BlockNetherPlant("crimson_fungus", true, false));
    public static final Block WARPED_FUNGUS = add(new BlockNetherPlant("warped_fungus", false, true));
    public static final Block CRIMSON_ROOTS = add(new BlockNetherPlant("crimson_roots", false, false));
    public static final Block WARPED_ROOTS = add(new BlockNetherPlant("warped_roots", false, false));
    public static final Block NETHER_SPROUTS = add(new BlockNetherPlant("nether_sprouts", false, false));
    public static final Block WEEPING_VINES = add(new SpecialBlocks116.NetherVine("weeping_vines"));
    public static final Block TWISTING_VINES = add(new SpecialBlocks116.NetherVine("twisting_vines"));

    // Crimson Wood Set
    public static final Block CRIMSON_STEM = add(new BlockPillar116("crimson_stem", Material.WOOD, SoundType.WOOD, 2.0F, 2.0F));
    public static final Block STRIPPED_CRIMSON_STEM = add(new BlockPillar116("stripped_crimson_stem", Material.WOOD, SoundType.WOOD, 2.0F, 2.0F));
    public static final Block CRIMSON_HYPHAE = add(new BlockPillar116("crimson_hyphae", Material.WOOD, SoundType.WOOD, 2.0F, 2.0F));
    public static final Block STRIPPED_CRIMSON_HYPHAE = add(new BlockPillar116("stripped_crimson_hyphae", Material.WOOD, SoundType.WOOD, 2.0F, 2.0F));
    public static final Block CRIMSON_PLANKS = add(new BlockSimple116("crimson_planks", Material.WOOD, SoundType.WOOD, 2.0F, 3.0F));
    public static final Block CRIMSON_STAIRS = add(new BlockStairs116("crimson_stairs", CRIMSON_PLANKS.getDefaultState()));
    public static final Block CRIMSON_SLAB = add(new SpecialBlocks116.Slab116("crimson_slab", Material.WOOD, SoundType.WOOD, 2.0F, 3.0F));
    public static final Block CRIMSON_DOOR = addDoor(new SpecialBlocks116.Door116("crimson_door", () -> ModItems.CRIMSON_DOOR_ITEM));
    public static final Block CRIMSON_FENCE = add(new WoodBlockHelpers.Fence("crimson_fence"));
    public static final Block CRIMSON_FENCE_GATE = add(new WoodBlockHelpers.FenceGate("crimson_fence_gate"));
    public static final Block CRIMSON_TRAPDOOR = add(new WoodBlockHelpers.Trapdoor("crimson_trapdoor"));
    public static final Block CRIMSON_PRESSURE_PLATE = add(new WoodBlockHelpers.PressurePlate("crimson_pressure_plate"));
    public static final Block CRIMSON_BUTTON = add(new WoodBlockHelpers.Button("crimson_button"));

    // Warped Wood Set
    public static final Block WARPED_STEM = add(new BlockPillar116("warped_stem", Material.WOOD, SoundType.WOOD, 2.0F, 2.0F));
    public static final Block STRIPPED_WARPED_STEM = add(new BlockPillar116("stripped_warped_stem", Material.WOOD, SoundType.WOOD, 2.0F, 2.0F));
    public static final Block WARPED_HYPHAE = add(new BlockPillar116("warped_hyphae", Material.WOOD, SoundType.WOOD, 2.0F, 2.0F));
    public static final Block STRIPPED_WARPED_HYPHAE = add(new BlockPillar116("stripped_warped_hyphae", Material.WOOD, SoundType.WOOD, 2.0F, 2.0F));
    public static final Block WARPED_PLANKS = add(new BlockSimple116("warped_planks", Material.WOOD, SoundType.WOOD, 2.0F, 3.0F));
    public static final Block WARPED_STAIRS = add(new BlockStairs116("warped_stairs", WARPED_PLANKS.getDefaultState()));
    public static final Block WARPED_SLAB = add(new SpecialBlocks116.Slab116("warped_slab", Material.WOOD, SoundType.WOOD, 2.0F, 3.0F));
    public static final Block WARPED_DOOR = addDoor(new SpecialBlocks116.Door116("warped_door", () -> ModItems.WARPED_DOOR_ITEM));
    public static final Block WARPED_FENCE = add(new WoodBlockHelpers.Fence("warped_fence"));
    public static final Block WARPED_FENCE_GATE = add(new WoodBlockHelpers.FenceGate("warped_fence_gate"));
    public static final Block WARPED_TRAPDOOR = add(new WoodBlockHelpers.Trapdoor("warped_trapdoor"));
    public static final Block WARPED_PRESSURE_PLATE = add(new WoodBlockHelpers.PressurePlate("warped_pressure_plate"));
    public static final Block WARPED_BUTTON = add(new WoodBlockHelpers.Button("warped_button"));

    // Blackstone & Basalt
    public static final Block BLACKSTONE = add(new BlockSimple116("blackstone", Material.ROCK, SoundType.STONE, 1.5F, 6.0F, "pickaxe", 0, 0.0F));
    public static final Block BLACKSTONE_STAIRS = add(new BlockStairs116("blackstone_stairs", BLACKSTONE.getDefaultState()));
    public static final Block BLACKSTONE_SLAB = add(new SpecialBlocks116.Slab116("blackstone_slab", Material.ROCK, SoundType.STONE, 1.5F, 6.0F));
    public static final Block BLACKSTONE_WALL = add(new BlockWall116("blackstone_wall", BLACKSTONE));
    public static final Block GILDED_BLACKSTONE = add(new SpecialBlocks116.GoldDropOre("gilded_blackstone", true));
    public static final Block POLISHED_BLACKSTONE = add(new BlockSimple116("polished_blackstone", Material.ROCK, SoundType.STONE, 2.0F, 6.0F, "pickaxe", 0, 0.0F));
    public static final Block POLISHED_BLACKSTONE_STAIRS = add(new BlockStairs116("polished_blackstone_stairs", POLISHED_BLACKSTONE.getDefaultState()));
    public static final Block POLISHED_BLACKSTONE_SLAB = add(new SpecialBlocks116.Slab116("polished_blackstone_slab", Material.ROCK, SoundType.STONE, 2.0F, 6.0F));
    public static final Block POLISHED_BLACKSTONE_WALL = add(new BlockWall116("polished_blackstone_wall", POLISHED_BLACKSTONE));
    public static final Block CHISELED_POLISHED_BLACKSTONE = add(new BlockSimple116("chiseled_polished_blackstone", Material.ROCK, SoundType.STONE, 1.5F, 6.0F, "pickaxe", 0, 0.0F));
    public static final Block POLISHED_BLACKSTONE_BRICKS = add(new BlockSimple116("polished_blackstone_bricks", Material.ROCK, SoundType.STONE, 1.5F, 6.0F, "pickaxe", 0, 0.0F));
    public static final Block CRACKED_POLISHED_BLACKSTONE_BRICKS = add(new BlockSimple116("cracked_polished_blackstone_bricks", Material.ROCK, SoundType.STONE, 1.5F, 6.0F, "pickaxe", 0, 0.0F));
    public static final Block POLISHED_BLACKSTONE_BRICK_STAIRS = add(new BlockStairs116("polished_blackstone_brick_stairs", POLISHED_BLACKSTONE_BRICKS.getDefaultState()));
    public static final Block POLISHED_BLACKSTONE_BRICK_SLAB = add(new SpecialBlocks116.Slab116("polished_blackstone_brick_slab", Material.ROCK, SoundType.STONE, 1.5F, 6.0F));
    public static final Block POLISHED_BLACKSTONE_BRICK_WALL = add(new BlockWall116("polished_blackstone_brick_wall", POLISHED_BLACKSTONE_BRICKS));
    public static final Block BASALT = add(new BlockPillar116("basalt", Material.ROCK, SoundType.STONE, 1.25F, 4.2F));
    public static final Block POLISHED_BASALT = add(new BlockPillar116("polished_basalt", Material.ROCK, SoundType.STONE, 1.25F, 4.2F));

    // Ores, Bricks, Soul & Utility Blocks
    public static final Block NETHER_GOLD_ORE = add(new SpecialBlocks116.GoldDropOre("nether_gold_ore", false));
    public static final Block CHISELED_NETHER_BRICKS = add(new BlockSimple116("chiseled_nether_bricks", Material.ROCK, SoundType.STONE, 2.0F, 6.0F, "pickaxe", 0, 0.0F));
    public static final Block CRACKED_NETHER_BRICKS = add(new BlockSimple116("cracked_nether_bricks", Material.ROCK, SoundType.STONE, 2.0F, 6.0F, "pickaxe", 0, 0.0F));
    public static final Block QUARTZ_BRICKS = add(new BlockSimple116("quartz_bricks", Material.ROCK, SoundType.STONE, 0.8F, 0.8F, "pickaxe", 0, 0.0F));
    public static final Block SOUL_SOIL = add(new BlockSimple116("soul_soil", Material.SAND, SoundType.GROUND, 0.5F, 0.5F, "shovel", 0, 0.0F));
    public static final Block SOUL_TORCH = add(new SpecialBlocks116.SoulTorch());
    public static final Block SOUL_LANTERN = add(new SpecialBlocks116.SoulLantern());
    public static final Block CRYING_OBSIDIAN = add(new BlockSimple116("crying_obsidian", Material.ROCK, SoundType.STONE, 50.0F, 1200.0F, "pickaxe", 3, 0.6667F));
    public static final Block RESPAWN_ANCHOR = add(new SpecialBlocks116.RespawnAnchor());
    public static final Block LODESTONE = add(new SpecialBlocks116.Lodestone());
    public static final Block TARGET = add(new SpecialBlocks116.Target());
    public static final Block CHAIN = add(new SpecialBlocks116.Chain());

    private ModBlocks() {}
    private static Block add(Block b) { ALL_BLOCKS.add(b); return b; }
    private static Block addDoor(Block b) { DOOR_BLOCKS.add(b); return b; }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll(ALL_BLOCKS.toArray(new Block[0]));
        event.getRegistry().registerAll(DOOR_BLOCKS.toArray(new Block[0]));
    }

    @SubscribeEvent
    public static void registerItemBlocks(RegistryEvent.Register<Item> event) {
        for (Block b : ALL_BLOCKS) {
            ItemBlock ib = b instanceof SpecialBlocks116.Slab116 ? new SpecialBlocks116.SlabItem(b) : new ItemBlock(b);
            ib.setRegistryName(b.getRegistryName());
            event.getRegistry().register(ib);
        }
    }
}
