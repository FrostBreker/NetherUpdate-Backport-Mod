package fr.frostbreker.netherite.init;

import cpw.mods.fml.common.registry.GameRegistry;
import fr.frostbreker.netherite.NetherUpdateMod;
import fr.frostbreker.netherite.block.Blocks116;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public final class ModBlocks {
    private static final String ID = NetherUpdateMod.MOD_ID + ":";

    public static Block ANCIENT_DEBRIS, NETHERITE_BLOCK;
    public static Block CRIMSON_NYLIUM, WARPED_NYLIUM, NETHER_WART_BLOCK, WARPED_WART_BLOCK, SHROOMLIGHT;
    public static Block CRIMSON_FUNGUS, WARPED_FUNGUS, CRIMSON_ROOTS, WARPED_ROOTS, NETHER_SPROUTS, WEEPING_VINES, TWISTING_VINES;
    public static Block CRIMSON_STEM, STRIPPED_CRIMSON_STEM, CRIMSON_HYPHAE, STRIPPED_CRIMSON_HYPHAE;
    public static Block CRIMSON_PLANKS, CRIMSON_STAIRS, CRIMSON_SLAB, CRIMSON_DOOR, CRIMSON_FENCE, CRIMSON_FENCE_GATE, CRIMSON_TRAPDOOR, CRIMSON_PRESSURE_PLATE, CRIMSON_BUTTON;
    public static Block WARPED_STEM, STRIPPED_WARPED_STEM, WARPED_HYPHAE, STRIPPED_WARPED_HYPHAE;
    public static Block WARPED_PLANKS, WARPED_STAIRS, WARPED_SLAB, WARPED_DOOR, WARPED_FENCE, WARPED_FENCE_GATE, WARPED_TRAPDOOR, WARPED_PRESSURE_PLATE, WARPED_BUTTON;
    public static Block BLACKSTONE, BLACKSTONE_STAIRS, BLACKSTONE_SLAB, BLACKSTONE_WALL, GILDED_BLACKSTONE;
    public static Block POLISHED_BLACKSTONE, POLISHED_BLACKSTONE_STAIRS, POLISHED_BLACKSTONE_SLAB, POLISHED_BLACKSTONE_WALL, CHISELED_POLISHED_BLACKSTONE;
    public static Block POLISHED_BLACKSTONE_BRICKS, CRACKED_POLISHED_BLACKSTONE_BRICKS, POLISHED_BLACKSTONE_BRICK_STAIRS, POLISHED_BLACKSTONE_BRICK_SLAB, POLISHED_BLACKSTONE_BRICK_WALL;
    public static Block BASALT, POLISHED_BASALT;
    public static Block NETHER_GOLD_ORE, CHISELED_NETHER_BRICKS, CRACKED_NETHER_BRICKS, QUARTZ_BRICKS;
    public static Block SOUL_SOIL, SOUL_TORCH, SOUL_LANTERN, CRYING_OBSIDIAN, RESPAWN_ANCHOR, LODESTONE, TARGET, CHAIN;

    private ModBlocks() {}

    public static void registerAll() {
        ANCIENT_DEBRIS = reg("ancient_debris", new Blocks116.TopSideBottom("ancient_debris", Material.iron, Block.soundTypeStone, 30.0F, 1200.0F, "pickaxe", 3, 0.0F, ID + "ancient_debris_top", ID + "ancient_debris_side", ID + "ancient_debris_top"));
        NETHERITE_BLOCK = reg("netherite_block", new Blocks116.Simple("netherite_block", Material.iron, Block.soundTypeMetal, 50.0F, 1200.0F, "pickaxe", 3, 0.0F));

        CRIMSON_NYLIUM = reg("crimson_nylium", new Blocks116.Nylium("crimson_nylium", false, ID + "crimson_nylium", ID + "crimson_nylium_side"));
        WARPED_NYLIUM = reg("warped_nylium", new Blocks116.Nylium("warped_nylium", true, ID + "warped_nylium", ID + "warped_nylium_side"));
        NETHER_WART_BLOCK = reg("nether_wart_block", new Blocks116.Simple("nether_wart_block", Material.grass, Block.soundTypeGrass, 1.0F, 1.0F, null, -1, 0.0F));
        WARPED_WART_BLOCK = reg("warped_wart_block", new Blocks116.Simple("warped_wart_block", Material.grass, Block.soundTypeGrass, 1.0F, 1.0F, null, -1, 0.0F));
        SHROOMLIGHT = reg("shroomlight", new Blocks116.Simple("shroomlight", Material.grass, Block.soundTypeGrass, 1.0F, 1.0F, null, -1, 1.0F));
        CRIMSON_FUNGUS = reg("crimson_fungus", new Blocks116.Plant("crimson_fungus"));
        WARPED_FUNGUS = reg("warped_fungus", new Blocks116.Plant("warped_fungus"));
        CRIMSON_ROOTS = reg("crimson_roots", new Blocks116.Plant("crimson_roots"));
        WARPED_ROOTS = reg("warped_roots", new Blocks116.Plant("warped_roots"));
        NETHER_SPROUTS = reg("nether_sprouts", new Blocks116.Plant("nether_sprouts"));
        WEEPING_VINES = reg("weeping_vines", new Blocks116.Vine("weeping_vines"));
        TWISTING_VINES = reg("twisting_vines", new Blocks116.Vine("twisting_vines"));

        CRIMSON_STEM = reg("crimson_stem", new Blocks116.Pillar("crimson_stem", Material.wood, Block.soundTypeWood, 2.0F, 2.0F, ID + "crimson_stem_top", ID + "crimson_stem"));
        STRIPPED_CRIMSON_STEM = reg("stripped_crimson_stem", new Blocks116.Pillar("stripped_crimson_stem", Material.wood, Block.soundTypeWood, 2.0F, 2.0F, ID + "stripped_crimson_stem_top", ID + "stripped_crimson_stem"));
        CRIMSON_HYPHAE = reg("crimson_hyphae", new Blocks116.Pillar("crimson_hyphae", Material.wood, Block.soundTypeWood, 2.0F, 2.0F, ID + "crimson_stem", ID + "crimson_stem"));
        STRIPPED_CRIMSON_HYPHAE = reg("stripped_crimson_hyphae", new Blocks116.Pillar("stripped_crimson_hyphae", Material.wood, Block.soundTypeWood, 2.0F, 2.0F, ID + "stripped_crimson_stem", ID + "stripped_crimson_stem"));
        CRIMSON_PLANKS = reg("crimson_planks", new Blocks116.Simple("crimson_planks", Material.wood, Block.soundTypeWood, 2.0F, 3.0F, null, -1, 0.0F));
        CRIMSON_STAIRS = reg("crimson_stairs", new Blocks116.Stairs("crimson_stairs", CRIMSON_PLANKS));
        CRIMSON_SLAB = reg("crimson_slab", new Blocks116.Slab("crimson_slab", Material.wood, Block.soundTypeWood, 2.0F, 3.0F, "crimson_planks"));
        CRIMSON_DOOR = reg("crimson_door", new Blocks116.Door("crimson_door"));
        CRIMSON_FENCE = reg("crimson_fence", new Blocks116.Fence("crimson_fence", "crimson_planks"));
        CRIMSON_FENCE_GATE = reg("crimson_fence_gate", new Blocks116.Gate("crimson_fence_gate", CRIMSON_PLANKS));
        CRIMSON_TRAPDOOR = reg("crimson_trapdoor", new Blocks116.Trapdoor("crimson_trapdoor"));
        CRIMSON_PRESSURE_PLATE = reg("crimson_pressure_plate", new Blocks116.Plate("crimson_pressure_plate", "crimson_planks"));
        CRIMSON_BUTTON = reg("crimson_button", new Blocks116.Button("crimson_button", CRIMSON_PLANKS));

        WARPED_STEM = reg("warped_stem", new Blocks116.Pillar("warped_stem", Material.wood, Block.soundTypeWood, 2.0F, 2.0F, ID + "warped_stem_top", ID + "warped_stem"));
        STRIPPED_WARPED_STEM = reg("stripped_warped_stem", new Blocks116.Pillar("stripped_warped_stem", Material.wood, Block.soundTypeWood, 2.0F, 2.0F, ID + "stripped_warped_stem_top", ID + "stripped_warped_stem"));
        WARPED_HYPHAE = reg("warped_hyphae", new Blocks116.Pillar("warped_hyphae", Material.wood, Block.soundTypeWood, 2.0F, 2.0F, ID + "warped_stem", ID + "warped_stem"));
        STRIPPED_WARPED_HYPHAE = reg("stripped_warped_hyphae", new Blocks116.Pillar("stripped_warped_hyphae", Material.wood, Block.soundTypeWood, 2.0F, 2.0F, ID + "stripped_warped_stem", ID + "stripped_warped_stem"));
        WARPED_PLANKS = reg("warped_planks", new Blocks116.Simple("warped_planks", Material.wood, Block.soundTypeWood, 2.0F, 3.0F, null, -1, 0.0F));
        WARPED_STAIRS = reg("warped_stairs", new Blocks116.Stairs("warped_stairs", WARPED_PLANKS));
        WARPED_SLAB = reg("warped_slab", new Blocks116.Slab("warped_slab", Material.wood, Block.soundTypeWood, 2.0F, 3.0F, "warped_planks"));
        WARPED_DOOR = reg("warped_door", new Blocks116.Door("warped_door"));
        WARPED_FENCE = reg("warped_fence", new Blocks116.Fence("warped_fence", "warped_planks"));
        WARPED_FENCE_GATE = reg("warped_fence_gate", new Blocks116.Gate("warped_fence_gate", WARPED_PLANKS));
        WARPED_TRAPDOOR = reg("warped_trapdoor", new Blocks116.Trapdoor("warped_trapdoor"));
        WARPED_PRESSURE_PLATE = reg("warped_pressure_plate", new Blocks116.Plate("warped_pressure_plate", "warped_planks"));
        WARPED_BUTTON = reg("warped_button", new Blocks116.Button("warped_button", WARPED_PLANKS));

        BLACKSTONE = reg("blackstone", new Blocks116.TopSideBottom("blackstone", Material.rock, Block.soundTypeStone, 1.5F, 6.0F, "pickaxe", 0, 0.0F, ID + "blackstone_top", ID + "blackstone", ID + "blackstone_top"));
        BLACKSTONE_STAIRS = reg("blackstone_stairs", new Blocks116.Stairs("blackstone_stairs", BLACKSTONE));
        BLACKSTONE_SLAB = reg("blackstone_slab", new Blocks116.Slab("blackstone_slab", Material.rock, Block.soundTypeStone, 1.5F, 6.0F, "blackstone"));
        BLACKSTONE_WALL = reg("blackstone_wall", new Blocks116.Wall("blackstone_wall", BLACKSTONE));
        GILDED_BLACKSTONE = reg("gilded_blackstone", new Blocks116.GoldOre("gilded_blackstone", true));
        POLISHED_BLACKSTONE = reg("polished_blackstone", new Blocks116.Simple("polished_blackstone", Material.rock, Block.soundTypeStone, 2.0F, 6.0F, "pickaxe", 0, 0.0F));
        POLISHED_BLACKSTONE_STAIRS = reg("polished_blackstone_stairs", new Blocks116.Stairs("polished_blackstone_stairs", POLISHED_BLACKSTONE));
        POLISHED_BLACKSTONE_SLAB = reg("polished_blackstone_slab", new Blocks116.Slab("polished_blackstone_slab", Material.rock, Block.soundTypeStone, 2.0F, 6.0F, "polished_blackstone"));
        POLISHED_BLACKSTONE_WALL = reg("polished_blackstone_wall", new Blocks116.Wall("polished_blackstone_wall", POLISHED_BLACKSTONE));
        CHISELED_POLISHED_BLACKSTONE = reg("chiseled_polished_blackstone", new Blocks116.Simple("chiseled_polished_blackstone", Material.rock, Block.soundTypeStone, 1.5F, 6.0F, "pickaxe", 0, 0.0F));
        POLISHED_BLACKSTONE_BRICKS = reg("polished_blackstone_bricks", new Blocks116.Simple("polished_blackstone_bricks", Material.rock, Block.soundTypeStone, 1.5F, 6.0F, "pickaxe", 0, 0.0F));
        CRACKED_POLISHED_BLACKSTONE_BRICKS = reg("cracked_polished_blackstone_bricks", new Blocks116.Simple("cracked_polished_blackstone_bricks", Material.rock, Block.soundTypeStone, 1.5F, 6.0F, "pickaxe", 0, 0.0F));
        POLISHED_BLACKSTONE_BRICK_STAIRS = reg("polished_blackstone_brick_stairs", new Blocks116.Stairs("polished_blackstone_brick_stairs", POLISHED_BLACKSTONE_BRICKS));
        POLISHED_BLACKSTONE_BRICK_SLAB = reg("polished_blackstone_brick_slab", new Blocks116.Slab("polished_blackstone_brick_slab", Material.rock, Block.soundTypeStone, 1.5F, 6.0F, "polished_blackstone_bricks"));
        POLISHED_BLACKSTONE_BRICK_WALL = reg("polished_blackstone_brick_wall", new Blocks116.Wall("polished_blackstone_brick_wall", POLISHED_BLACKSTONE_BRICKS));

        BASALT = reg("basalt", new Blocks116.Pillar("basalt", Material.rock, Block.soundTypeStone, 1.25F, 4.2F, ID + "basalt_top", ID + "basalt_side"));
        POLISHED_BASALT = reg("polished_basalt", new Blocks116.Pillar("polished_basalt", Material.rock, Block.soundTypeStone, 1.25F, 4.2F, ID + "polished_basalt_top", ID + "polished_basalt_side"));

        NETHER_GOLD_ORE = reg("nether_gold_ore", new Blocks116.GoldOre("nether_gold_ore", false));
        CHISELED_NETHER_BRICKS = reg("chiseled_nether_bricks", new Blocks116.Simple("chiseled_nether_bricks", Material.rock, Block.soundTypeStone, 2.0F, 6.0F, "pickaxe", 0, 0.0F));
        CRACKED_NETHER_BRICKS = reg("cracked_nether_bricks", new Blocks116.Simple("cracked_nether_bricks", Material.rock, Block.soundTypeStone, 2.0F, 6.0F, "pickaxe", 0, 0.0F));
        QUARTZ_BRICKS = reg("quartz_bricks", new Blocks116.Simple("quartz_bricks", Material.rock, Block.soundTypeStone, 0.8F, 0.8F, "pickaxe", 0, 0.0F));
        SOUL_SOIL = reg("soul_soil", new Blocks116.Simple("soul_soil", Material.sand, Block.soundTypeSand, 0.5F, 0.5F, "shovel", 0, 0.0F));
        SOUL_TORCH = reg("soul_torch", new Blocks116.SoulTorch());
        SOUL_LANTERN = reg("soul_lantern", new Blocks116.SoulLantern());
        CRYING_OBSIDIAN = reg("crying_obsidian", new Blocks116.Simple("crying_obsidian", Material.rock, Block.soundTypeStone, 50.0F, 1200.0F, "pickaxe", 3, 0.6667F));
        RESPAWN_ANCHOR = reg("respawn_anchor", new Blocks116.RespawnAnchor());
        LODESTONE = reg("lodestone", new Blocks116.Lodestone(ID + "lodestone_top", ID + "lodestone_side"));
        TARGET = reg("target", new Blocks116.Target(ID + "target_top", ID + "target_side"));
        CHAIN = reg("chain", new Blocks116.Chain());
    }

    private static Block reg(String name, Block b) {
        if (b instanceof Blocks116.Slab) GameRegistry.registerBlock(b, Blocks116.SlabItem.class, name);
        else GameRegistry.registerBlock(b, name);
        return b;
    }
}
