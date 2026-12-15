package fr.frostbreker.netherite.item;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemRecord;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.SoundEvent;

public final class ItemNetheriteGear {
    private ItemNetheriteGear() {}

    public static class Simple extends Item {
        public Simple(String name) {
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
        }
    }

    public static class Sword extends ItemSword {
        public Sword(String name, ToolMaterial mat) {
            super(mat);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
        }
    }

    public static class Pickaxe extends ItemPickaxe {
        public Pickaxe(String name, ToolMaterial mat) {
            super(mat);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
        }
    }

    public static class Axe extends ItemAxe {
        public Axe(String name, ToolMaterial mat) {
            super(mat, 9.0F, -3.0F);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
        }
    }

    public static class Shovel extends ItemSpade {
        public Shovel(String name, ToolMaterial mat) {
            super(mat);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
        }
    }

    public static class Hoe extends ItemHoe {
        public Hoe(String name, ToolMaterial mat) {
            super(mat);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
        }

        /** Vanilla 1.16 netherite hoe: attack damage 1, attack speed 4. */
        @Override
        public com.google.common.collect.Multimap<String, net.minecraft.entity.ai.attributes.AttributeModifier> getItemAttributeModifiers(EntityEquipmentSlot slot) {
            com.google.common.collect.Multimap<String, net.minecraft.entity.ai.attributes.AttributeModifier> m = com.google.common.collect.HashMultimap.create();
            if (slot == EntityEquipmentSlot.MAINHAND) {
                m.put(net.minecraft.entity.SharedMonsterAttributes.ATTACK_DAMAGE.getName(),
                        new net.minecraft.entity.ai.attributes.AttributeModifier(ATTACK_DAMAGE_MODIFIER, "Weapon modifier", 0.0D, 0));
                m.put(net.minecraft.entity.SharedMonsterAttributes.ATTACK_SPEED.getName(),
                        new net.minecraft.entity.ai.attributes.AttributeModifier(ATTACK_SPEED_MODIFIER, "Weapon modifier", 0.0D, 0));
            }
            return m;
        }
    }

    public static class Armor extends ItemArmor {
        private static final java.util.UUID[] KB_UUIDS = new java.util.UUID[]{
                java.util.UUID.fromString("845DB27C-C624-495F-8C9F-6020A9A58B6B"),
                java.util.UUID.fromString("D8499B04-0E66-4726-AB29-64469D734E0D"),
                java.util.UUID.fromString("9F3D476D-C118-4544-8365-64846904B48E"),
                java.util.UUID.fromString("2AD3F246-FEE1-4E67-B886-69FD380BB150")
        };

        public Armor(String name, ArmorMaterial mat, int renderIndex, EntityEquipmentSlot slot) {
            super(mat, renderIndex, slot);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
        }

        @Override
        public com.google.common.collect.Multimap<String, net.minecraft.entity.ai.attributes.AttributeModifier> getItemAttributeModifiers(EntityEquipmentSlot slot) {
            com.google.common.collect.Multimap<String, net.minecraft.entity.ai.attributes.AttributeModifier> map = super.getItemAttributeModifiers(slot);
            if (slot == this.armorType) {
                map.put(net.minecraft.entity.SharedMonsterAttributes.KNOCKBACK_RESISTANCE.getName(),
                        new net.minecraft.entity.ai.attributes.AttributeModifier(KB_UUIDS[slot.getIndex()], "Netherite knockback resistance", 0.1D, 0));
            }
            return map;
        }

        @Override
        public String getArmorTexture(ItemStack stack, Entity entity, EntityEquipmentSlot slot, String type) {
            return NetherUpdateMod.MOD_ID + ":textures/models/armor/netherite_layer_" + (slot == EntityEquipmentSlot.LEGS ? "2" : "1") + ".png";
        }
    }

    public static class Disc extends ItemRecord {
        public Disc(String name, SoundEvent sound) {
            super(name, sound);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
        }
    }
}
