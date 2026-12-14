package fr.frostbreker.netherite.enchantment;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = NetherUpdateMod.MOD_ID)
public class EnchantmentSoulSpeed extends Enchantment {
    public static final Enchantment SOUL_SPEED = new EnchantmentSoulSpeed();

    public EnchantmentSoulSpeed() {
        super(Rarity.VERY_RARE, EnumEnchantmentType.ARMOR_FEET, new EntityEquipmentSlot[]{EntityEquipmentSlot.FEET});
        this.setRegistryName(NetherUpdateMod.id("soul_speed"));
        this.setName(NetherUpdateMod.MOD_ID + ".soul_speed");
    }

    @Override public int getMaxLevel() { return 3; }
    @Override public boolean isTreasureEnchantment() { return true; }

    @SubscribeEvent
    public static void registerEnchantments(RegistryEvent.Register<Enchantment> event) {
        event.getRegistry().register(SOUL_SPEED);
    }
}
