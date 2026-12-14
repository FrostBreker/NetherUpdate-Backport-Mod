package fr.frostbreker.netherite.init;

import cpw.mods.fml.common.registry.GameRegistry;
import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemRecord;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraftforge.common.util.EnumHelper;

public final class ModItems {
    public static final Item.ToolMaterial NETHERITE_TOOLS = EnumHelper.addToolMaterial("NETHERITE", 4, 2031, 9.0F, 4.0F, 15);
    public static final ItemArmor.ArmorMaterial NETHERITE_ARMOR = EnumHelper.addArmorMaterial("NETHERITE", 37, new int[]{3, 8, 6, 3}, 15);

    public static Item NETHERITE_SCRAP, NETHERITE_INGOT;
    public static Item NETHERITE_SWORD, NETHERITE_PICKAXE, NETHERITE_AXE, NETHERITE_SHOVEL, NETHERITE_HOE;
    public static Item NETHERITE_HELMET, NETHERITE_CHESTPLATE, NETHERITE_LEGGINGS, NETHERITE_BOOTS;
    public static Item WARPED_FUNGUS_ON_A_STICK, MUSIC_DISC_PIGSTEP;

    private ModItems() {}

    public static void registerAll() {
        NETHERITE_SCRAP = reg("netherite_scrap", simple("netherite_scrap"));
        NETHERITE_INGOT = reg("netherite_ingot", simple("netherite_ingot"));

        NETHERITE_SWORD = reg("netherite_sword", new ItemSword(NETHERITE_TOOLS) {{ setup(this, "netherite_sword"); }});
        NETHERITE_PICKAXE = reg("netherite_pickaxe", new ItemPickaxe(NETHERITE_TOOLS) {{ setup(this, "netherite_pickaxe"); }});
        NETHERITE_AXE = reg("netherite_axe", new ItemAxe(NETHERITE_TOOLS) {{ setup(this, "netherite_axe"); }});
        NETHERITE_SHOVEL = reg("netherite_shovel", new ItemSpade(NETHERITE_TOOLS) {{ setup(this, "netherite_shovel"); }});
        NETHERITE_HOE = reg("netherite_hoe", new ItemHoe(NETHERITE_TOOLS) {{ setup(this, "netherite_hoe"); }});

        NETHERITE_HELMET = reg("netherite_helmet", new NetheriteArmor("netherite_helmet", 0));
        NETHERITE_CHESTPLATE = reg("netherite_chestplate", new NetheriteArmor("netherite_chestplate", 1));
        NETHERITE_LEGGINGS = reg("netherite_leggings", new NetheriteArmor("netherite_leggings", 2));
        NETHERITE_BOOTS = reg("netherite_boots", new NetheriteArmor("netherite_boots", 3));

        WARPED_FUNGUS_ON_A_STICK = reg("warped_fungus_on_a_stick", simple("warped_fungus_on_a_stick").setMaxStackSize(1).setMaxDamage(100));
        MUSIC_DISC_PIGSTEP = reg("music_disc_pigstep", new PigstepDisc("music_disc_pigstep"));

        NETHERITE_TOOLS.setRepairItem(new ItemStack(NETHERITE_INGOT));
        NETHERITE_ARMOR.customCraftingMaterial = NETHERITE_INGOT;
    }

    public static boolean isFireproof(Item item) {
        return item == NETHERITE_SCRAP || item == NETHERITE_INGOT
                || item == NETHERITE_SWORD || item == NETHERITE_PICKAXE || item == NETHERITE_AXE
                || item == NETHERITE_SHOVEL || item == NETHERITE_HOE
                || item == NETHERITE_HELMET || item == NETHERITE_CHESTPLATE
                || item == NETHERITE_LEGGINGS || item == NETHERITE_BOOTS
                || item == Item.getItemFromBlock(ModBlocks.ANCIENT_DEBRIS)
                || item == Item.getItemFromBlock(ModBlocks.NETHERITE_BLOCK);
    }

    private static Item simple(String name) {
        Item i = new Item();
        setup(i, name);
        return i;
    }

    private static void setup(Item i, String name) {
        i.setUnlocalizedName(NetherUpdateMod.MOD_ID + "." + name);
        i.setTextureName(NetherUpdateMod.MOD_ID + ":" + name);
        i.setCreativeTab(NetherUpdateMod.TAB);
    }

    private static Item reg(String name, Item i) {
        GameRegistry.registerItem(i, name);
        return i;
    }

    private static class NetheriteArmor extends ItemArmor {
        private static final java.util.UUID[] KB_UUIDS = new java.util.UUID[]{
                java.util.UUID.fromString("845DB27C-C624-495F-8C9F-6020A9A58B6B"),
                java.util.UUID.fromString("D8499B04-0E66-4726-AB29-64469D734E0D"),
                java.util.UUID.fromString("9F3D476D-C118-4544-8365-64846904B48E"),
                java.util.UUID.fromString("2AD3F246-FEE1-4E67-B886-69FD380BB150")
        };

        public NetheriteArmor(String name, int armorType) {
            super(NETHERITE_ARMOR, 0, armorType);
            setup(this, name);
        }

        @SuppressWarnings({"unchecked", "rawtypes"})
        @Override
        public com.google.common.collect.Multimap getItemAttributeModifiers() {
            com.google.common.collect.Multimap map = super.getItemAttributeModifiers();
            map.put(net.minecraft.entity.SharedMonsterAttributes.knockbackResistance.getAttributeUnlocalizedName(),
                    new net.minecraft.entity.ai.attributes.AttributeModifier(KB_UUIDS[this.armorType], "Netherite knockback resistance", 0.1D, 0));
            return map;
        }

        @Override
        public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
            return NetherUpdateMod.MOD_ID + ":textures/models/armor/netherite_layer_" + (slot == 2 ? "2" : "1") + ".png";
        }
    }

    private static class PigstepDisc extends ItemRecord {
        public PigstepDisc(String name) {
            super(name);
            setup(this, name);
        }
    }
}
