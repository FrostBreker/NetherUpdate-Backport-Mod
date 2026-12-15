package fr.frostbreker.netherite.entity;

import fr.frostbreker.netherite.enchantment.EnchantmentSoulSpeed;
import fr.frostbreker.netherite.init.ModBlocks;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.PotionTypes;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionUtils;

import java.util.Random;

/** Vanilla 1.16.5 piglin_bartering loot table (total weight 459). */
public final class PiglinBarter {
    private PiglinBarter() {}

    public static ItemStack roll(Random rand) {
        int r = rand.nextInt(459);
        if ((r -= 5) < 0) return ItemEnchantedBook.getEnchantedItemStack(new EnchantmentData(EnchantmentSoulSpeed.SOUL_SPEED, 1 + rand.nextInt(3)));
        if ((r -= 8) < 0) {
            ItemStack boots = new ItemStack(Items.IRON_BOOTS);
            boots.addEnchantment(EnchantmentSoulSpeed.SOUL_SPEED, 1 + rand.nextInt(3));
            return boots;
        }
        if ((r -= 8) < 0) return PotionUtils.addPotionToItemStack(new ItemStack(Items.POTIONITEM), PotionTypes.FIRE_RESISTANCE);
        if ((r -= 8) < 0) return PotionUtils.addPotionToItemStack(new ItemStack(Items.SPLASH_POTION), PotionTypes.FIRE_RESISTANCE);
        if ((r -= 10) < 0) return PotionUtils.addPotionToItemStack(new ItemStack(Items.POTIONITEM), PotionTypes.WATER);
        if ((r -= 10) < 0) return new ItemStack(Items.IRON_NUGGET, between(rand, 10, 36));
        if ((r -= 10) < 0) return new ItemStack(Items.ENDER_PEARL, between(rand, 2, 4));
        if ((r -= 20) < 0) return new ItemStack(Items.STRING, between(rand, 3, 9));
        if ((r -= 20) < 0) return new ItemStack(Items.QUARTZ, between(rand, 5, 12));
        if ((r -= 40) < 0) return new ItemStack(Blocks.OBSIDIAN);
        if ((r -= 40) < 0) return new ItemStack(ModBlocks.CRYING_OBSIDIAN, between(rand, 1, 3));
        if ((r -= 40) < 0) return new ItemStack(Items.FIRE_CHARGE);
        if ((r -= 40) < 0) return new ItemStack(Items.LEATHER, between(rand, 2, 4));
        if ((r -= 40) < 0) return new ItemStack(Blocks.SOUL_SAND, between(rand, 2, 8));
        if ((r -= 40) < 0) return new ItemStack(Items.NETHERBRICK, between(rand, 2, 8));
        if ((r -= 40) < 0) return new ItemStack(Items.SPECTRAL_ARROW, between(rand, 6, 12));
        if ((r -= 40) < 0) return new ItemStack(Blocks.GRAVEL, between(rand, 8, 16));
        return new ItemStack(ModBlocks.BLACKSTONE, between(rand, 8, 16));
    }

    private static int between(Random rand, int min, int max) {
        return min + rand.nextInt(max - min + 1);
    }
}
