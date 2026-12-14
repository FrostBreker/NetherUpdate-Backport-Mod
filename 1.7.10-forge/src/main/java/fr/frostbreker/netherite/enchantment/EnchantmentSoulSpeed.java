package fr.frostbreker.netherite.enchantment;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;

public class EnchantmentSoulSpeed extends Enchantment {
    public static final Enchantment SOUL_SPEED = new EnchantmentSoulSpeed();

    public EnchantmentSoulSpeed() {
        super(196, 1, EnumEnchantmentType.armor_feet);
        this.setName(NetherUpdateMod.MOD_ID + ".soul_speed");
    }

    @Override public int getMaxLevel() { return 3; }
    @Override public int getMinEnchantability(int lvl) { return 10 * lvl; }
    @Override public int getMaxEnchantability(int lvl) { return getMinEnchantability(lvl) + 15; }
}
