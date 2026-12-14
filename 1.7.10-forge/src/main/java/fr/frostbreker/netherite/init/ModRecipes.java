package fr.frostbreker.netherite.init;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class ModRecipes {
    private ModRecipes() {}

    public static void registerAll() {
        // Smelting
        GameRegistry.addSmelting(ModBlocks.ANCIENT_DEBRIS, new ItemStack(ModItems.NETHERITE_SCRAP), 2.0F);
        GameRegistry.addSmelting(ModBlocks.NETHER_GOLD_ORE, new ItemStack(Items.gold_ingot), 1.0F);
        GameRegistry.addSmelting(ModBlocks.POLISHED_BLACKSTONE_BRICKS, new ItemStack(ModBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS), 0.1F);
        GameRegistry.addSmelting(Blocks.nether_brick, new ItemStack(ModBlocks.CRACKED_NETHER_BRICKS), 0.1F);

        // Netherite Ingot & Block
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_INGOT),
                ModItems.NETHERITE_SCRAP, ModItems.NETHERITE_SCRAP, ModItems.NETHERITE_SCRAP, ModItems.NETHERITE_SCRAP,
                Items.gold_ingot, Items.gold_ingot, Items.gold_ingot, Items.gold_ingot);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.NETHERITE_BLOCK), "NNN", "NNN", "NNN", 'N', ModItems.NETHERITE_INGOT);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_INGOT, 9), ModBlocks.NETHERITE_BLOCK);

        // Diamond -> Netherite upgrades
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_SWORD), Items.diamond_sword, ModItems.NETHERITE_INGOT);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_PICKAXE), Items.diamond_pickaxe, ModItems.NETHERITE_INGOT);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_AXE), Items.diamond_axe, ModItems.NETHERITE_INGOT);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_SHOVEL), Items.diamond_shovel, ModItems.NETHERITE_INGOT);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_HOE), Items.diamond_hoe, ModItems.NETHERITE_INGOT);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_HELMET), Items.diamond_helmet, ModItems.NETHERITE_INGOT);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_CHESTPLATE), Items.diamond_chestplate, ModItems.NETHERITE_INGOT);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_LEGGINGS), Items.diamond_leggings, ModItems.NETHERITE_INGOT);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_BOOTS), Items.diamond_boots, ModItems.NETHERITE_INGOT);

        // Wood sets
        GameRegistry.addShapelessRecipe(new ItemStack(ModBlocks.CRIMSON_PLANKS, 4), ModBlocks.CRIMSON_STEM);
        GameRegistry.addShapelessRecipe(new ItemStack(ModBlocks.WARPED_PLANKS, 4), ModBlocks.WARPED_STEM);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_STAIRS, 4), "P  ", "PP ", "PPP", 'P', ModBlocks.CRIMSON_PLANKS);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_STAIRS, 4), "P  ", "PP ", "PPP", 'P', ModBlocks.WARPED_PLANKS);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_FENCE, 3), "PSP", "PSP", 'P', ModBlocks.CRIMSON_PLANKS, 'S', Items.stick);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_FENCE, 3), "PSP", "PSP", 'P', ModBlocks.WARPED_PLANKS, 'S', Items.stick);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_FENCE_GATE), "SPS", "SPS", 'P', ModBlocks.CRIMSON_PLANKS, 'S', Items.stick);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_FENCE_GATE), "SPS", "SPS", 'P', ModBlocks.WARPED_PLANKS, 'S', Items.stick);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_TRAPDOOR, 2), "PPP", "PPP", 'P', ModBlocks.CRIMSON_PLANKS);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_TRAPDOOR, 2), "PPP", "PPP", 'P', ModBlocks.WARPED_PLANKS);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_SLAB, 6), "PPP", 'P', ModBlocks.CRIMSON_PLANKS);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_SLAB, 6), "PPP", 'P', ModBlocks.WARPED_PLANKS);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.BLACKSTONE_SLAB, 6), "PPP", 'P', ModBlocks.BLACKSTONE);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BLACKSTONE_SLAB, 6), "PPP", 'P', ModBlocks.POLISHED_BLACKSTONE);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BLACKSTONE_BRICK_SLAB, 6), "PPP", 'P', ModBlocks.POLISHED_BLACKSTONE_BRICKS);

        // Blackstone, Basalt, Utility
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BLACKSTONE, 4), "BB", "BB", 'B', ModBlocks.BLACKSTONE);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BLACKSTONE_BRICKS, 4), "BB", "BB", 'B', ModBlocks.POLISHED_BLACKSTONE);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BASALT, 4), "BB", "BB", 'B', ModBlocks.BASALT);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.QUARTZ_BRICKS, 4), "QQ", "QQ", 'Q', new ItemStack(Blocks.quartz_block, 1, 0));
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.RESPAWN_ANCHOR), "CCC", "GGG", "CCC", 'C', ModBlocks.CRYING_OBSIDIAN, 'G', Blocks.glowstone);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.LODESTONE), "SSS", "SNS", "SSS", 'S', new ItemStack(Blocks.stonebrick, 1, 3), 'N', ModItems.NETHERITE_INGOT);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.TARGET), " R ", "RHR", " R ", 'R', Items.redstone, 'H', Blocks.hay_block);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.SOUL_TORCH, 4), "C", "S", "O", 'C', Items.coal, 'S', Items.stick, 'O', ModBlocks.SOUL_SOIL);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.SOUL_LANTERN), "III", "ITI", "III", 'I', Items.iron_ingot, 'T', ModBlocks.SOUL_TORCH);
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CHAIN, 3), "I", "I", "I", 'I', Items.iron_ingot);
        GameRegistry.addShapelessRecipe(new ItemStack(ModItems.WARPED_FUNGUS_ON_A_STICK), Items.fishing_rod, ModBlocks.WARPED_FUNGUS);
    }
}
