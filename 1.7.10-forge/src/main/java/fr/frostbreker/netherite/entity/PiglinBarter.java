package fr.frostbreker.netherite.entity;

import fr.frostbreker.netherite.enchantment.EnchantmentSoulSpeed;
import fr.frostbreker.netherite.init.ModBlocks;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import java.util.Random;

/**
 * Vanilla 1.16.5 piglin_bartering loot table (total weight 459).
 * 1.7.10 has no iron nuggets or spectral arrows: iron ingots (1-4, the same iron as 10-36 nuggets)
 * and plain arrows (6-12) stand in for them.
 */
public final class PiglinBarter {
    private PiglinBarter() {}

    public static ItemStack roll(Random rand) {
        int r = rand.nextInt(459);
        if ((r -= 5) < 0) return Items.enchanted_book.getEnchantedItemStack(new EnchantmentData(EnchantmentSoulSpeed.SOUL_SPEED, 1 + rand.nextInt(3)));
        if ((r -= 8) < 0) {
            ItemStack boots = new ItemStack(Items.iron_boots);
            boots.addEnchantment(EnchantmentSoulSpeed.SOUL_SPEED, 1 + rand.nextInt(3));
            return boots;
        }
        if ((r -= 8) < 0) return new ItemStack(Items.potionitem, 1, 8195);
        if ((r -= 8) < 0) return new ItemStack(Items.potionitem, 1, 16387);
        if ((r -= 10) < 0) return new ItemStack(Items.potionitem, 1, 0);
        if ((r -= 10) < 0) return new ItemStack(Items.iron_ingot, between(rand, 1, 4));
        if ((r -= 10) < 0) return new ItemStack(Items.ender_pearl, between(rand, 2, 4));
        if ((r -= 20) < 0) return new ItemStack(Items.string, between(rand, 3, 9));
        if ((r -= 20) < 0) return new ItemStack(Items.quartz, between(rand, 5, 12));
        if ((r -= 40) < 0) return new ItemStack(Blocks.obsidian);
        if ((r -= 40) < 0) return new ItemStack(ModBlocks.CRYING_OBSIDIAN, between(rand, 1, 3));
        if ((r -= 40) < 0) return new ItemStack(Items.fire_charge);
        if ((r -= 40) < 0) return new ItemStack(Items.leather, between(rand, 2, 4));
        if ((r -= 40) < 0) return new ItemStack(Blocks.soul_sand, between(rand, 2, 8));
        if ((r -= 40) < 0) return new ItemStack(Items.netherbrick, between(rand, 2, 8));
        if ((r -= 40) < 0) return new ItemStack(Items.arrow, between(rand, 6, 12));
        if ((r -= 40) < 0) return new ItemStack(Blocks.gravel, between(rand, 8, 16));
        return new ItemStack(ModBlocks.BLACKSTONE, between(rand, 8, 16));
    }

    private static int between(Random rand, int min, int max) {
        return min + rand.nextInt(max - min + 1);
    }
}
