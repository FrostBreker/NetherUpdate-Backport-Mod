package fr.frostbreker.netherite.init;

import cpw.mods.fml.common.registry.GameRegistry;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class ModRecipes {
    private ModRecipes() {}

    public static void registerAll() {
        // Smelting
        if (on("netherite:netherite_gear")) {
            GameRegistry.addSmelting(ModBlocks.ANCIENT_DEBRIS, new ItemStack(ModItems.NETHERITE_SCRAP), 2.0F);
        }
        GameRegistry.addSmelting(ModBlocks.NETHER_GOLD_ORE, new ItemStack(Items.gold_ingot), 1.0F);
        if (on("netherite:blackstone_basalt")) {
            GameRegistry.addSmelting(ModBlocks.POLISHED_BLACKSTONE_BRICKS, new ItemStack(ModBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS), 0.1F);
        }
        GameRegistry.addSmelting(Blocks.nether_brick, new ItemStack(ModBlocks.CRACKED_NETHER_BRICKS), 0.1F);

        // Netherite Ingot & Block
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_INGOT),
                    ModItems.NETHERITE_SCRAP, ModItems.NETHERITE_SCRAP, ModItems.NETHERITE_SCRAP, ModItems.NETHERITE_SCRAP,
                    Items.gold_ingot, Items.gold_ingot, Items.gold_ingot, Items.gold_ingot);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.NETHERITE_BLOCK), "NNN", "NNN", "NNN", 'N', ModItems.NETHERITE_INGOT);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_INGOT, 9), ModBlocks.NETHERITE_BLOCK);
        }

        // Diamond -> Netherite upgrades
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_SWORD), Items.diamond_sword, ModItems.NETHERITE_INGOT);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_PICKAXE), Items.diamond_pickaxe, ModItems.NETHERITE_INGOT);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_AXE), Items.diamond_axe, ModItems.NETHERITE_INGOT);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_SHOVEL), Items.diamond_shovel, ModItems.NETHERITE_INGOT);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_HOE), Items.diamond_hoe, ModItems.NETHERITE_INGOT);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_HELMET), Items.diamond_helmet, ModItems.NETHERITE_INGOT);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_CHESTPLATE), Items.diamond_chestplate, ModItems.NETHERITE_INGOT);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_LEGGINGS), Items.diamond_leggings, ModItems.NETHERITE_INGOT);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.NETHERITE_BOOTS), Items.diamond_boots, ModItems.NETHERITE_INGOT);
        }

        // Wood sets
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModBlocks.CRIMSON_PLANKS, 4), ModBlocks.CRIMSON_STEM);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModBlocks.WARPED_PLANKS, 4), ModBlocks.WARPED_STEM);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_STAIRS, 4), "P  ", "PP ", "PPP", 'P', ModBlocks.CRIMSON_PLANKS);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_STAIRS, 4), "P  ", "PP ", "PPP", 'P', ModBlocks.WARPED_PLANKS);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_FENCE, 3), "PSP", "PSP", 'P', ModBlocks.CRIMSON_PLANKS, 'S', Items.stick);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_FENCE, 3), "PSP", "PSP", 'P', ModBlocks.WARPED_PLANKS, 'S', Items.stick);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_FENCE_GATE), "SPS", "SPS", 'P', ModBlocks.CRIMSON_PLANKS, 'S', Items.stick);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_FENCE_GATE), "SPS", "SPS", 'P', ModBlocks.WARPED_PLANKS, 'S', Items.stick);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_TRAPDOOR, 2), "PPP", "PPP", 'P', ModBlocks.CRIMSON_PLANKS);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_TRAPDOOR, 2), "PPP", "PPP", 'P', ModBlocks.WARPED_PLANKS);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CRIMSON_SLAB, 6), "PPP", 'P', ModBlocks.CRIMSON_PLANKS);
        }
        if (on("netherite:crimson_warped_wood")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.WARPED_SLAB, 6), "PPP", 'P', ModBlocks.WARPED_PLANKS);
        }
        if (on("netherite:blackstone_basalt")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.BLACKSTONE_SLAB, 6), "PPP", 'P', ModBlocks.BLACKSTONE);
        }
        if (on("netherite:blackstone_basalt")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BLACKSTONE_SLAB, 6), "PPP", 'P', ModBlocks.POLISHED_BLACKSTONE);
        }
        if (on("netherite:blackstone_basalt")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BLACKSTONE_BRICK_SLAB, 6), "PPP", 'P', ModBlocks.POLISHED_BLACKSTONE_BRICKS);
        }

        // Blackstone, Basalt, Utility
        if (on("netherite:blackstone_basalt")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BLACKSTONE, 4), "BB", "BB", 'B', ModBlocks.BLACKSTONE);
        }
        if (on("netherite:blackstone_basalt")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BLACKSTONE_BRICKS, 4), "BB", "BB", 'B', ModBlocks.POLISHED_BLACKSTONE);
        }
        if (on("netherite:blackstone_basalt")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.POLISHED_BASALT, 4), "BB", "BB", 'B', ModBlocks.BASALT);
        }
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.QUARTZ_BRICKS, 4), "QQ", "QQ", 'Q', new ItemStack(Blocks.quartz_block, 1, 0));
        if (on("netherite:respawn_anchor")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.RESPAWN_ANCHOR), "CCC", "GGG", "CCC", 'C', ModBlocks.CRYING_OBSIDIAN, 'G', Blocks.glowstone);
        }
        if (on("netherite:netherite_gear")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.LODESTONE), "SSS", "SNS", "SSS", 'S', new ItemStack(Blocks.stonebrick, 1, 3), 'N', ModItems.NETHERITE_INGOT);
        }
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.TARGET), " R ", "RHR", " R ", 'R', Items.redstone, 'H', Blocks.hay_block);
        if (on("netherite:soul_blocks")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.SOUL_TORCH, 4), "C", "S", "O", 'C', Items.coal, 'S', Items.stick, 'O', ModBlocks.SOUL_SOIL);
        }
        if (on("netherite:soul_blocks")) {
            GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.SOUL_LANTERN), "III", "ITI", "III", 'I', Items.iron_ingot, 'T', ModBlocks.SOUL_TORCH);
        }
        GameRegistry.addShapedRecipe(new ItemStack(ModBlocks.CHAIN, 3), "I", "I", "I", 'I', Items.iron_ingot);
        if (on("netherite:nether_mobs")) {
            GameRegistry.addShapelessRecipe(new ItemStack(ModItems.WARPED_FUNGUS_ON_A_STICK), Items.fishing_rod, ModBlocks.WARPED_FUNGUS);
        }
    }

    /** Recipes of a feature listed in FrostBackportLib disabledFeatures are not registered. */
    private static boolean on(String featureId) {
        return BackportCapabilities.isFeatureEnabled(featureId);
    }
}
