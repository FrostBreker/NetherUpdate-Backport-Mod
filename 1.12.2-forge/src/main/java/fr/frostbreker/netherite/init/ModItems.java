package fr.frostbreker.netherite.init;

import fr.frostbreker.netherite.NetherUpdateMod;
import fr.frostbreker.netherite.item.ItemNetheriteGear;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = NetherUpdateMod.MOD_ID)
public final class ModItems {
    public static final List<Item> ALL_ITEMS = new ArrayList<>();

    public static final Item.ToolMaterial NETHERITE_TOOLS = EnumHelper.addToolMaterial(
            "NETHERITE", 4, 2031, 9.0F, 4.0F, 15);
    public static final ItemArmor.ArmorMaterial NETHERITE_ARMOR = EnumHelper.addArmorMaterial(
            "NETHERITE", NetherUpdateMod.MOD_ID + ":netherite", 37, new int[]{3, 6, 8, 3}, 15,
            SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, 3.0F);

    public static final Item NETHERITE_SCRAP = add(new ItemNetheriteGear.Simple("netherite_scrap"));
    public static final Item NETHERITE_INGOT = add(new ItemNetheriteGear.Simple("netherite_ingot"));

    public static final Item NETHERITE_SWORD = add(new ItemNetheriteGear.Sword("netherite_sword", NETHERITE_TOOLS));
    public static final Item NETHERITE_PICKAXE = add(new ItemNetheriteGear.Pickaxe("netherite_pickaxe", NETHERITE_TOOLS));
    public static final Item NETHERITE_AXE = add(new ItemNetheriteGear.Axe("netherite_axe", NETHERITE_TOOLS));
    public static final Item NETHERITE_SHOVEL = add(new ItemNetheriteGear.Shovel("netherite_shovel", NETHERITE_TOOLS));
    public static final Item NETHERITE_HOE = add(new ItemNetheriteGear.Hoe("netherite_hoe", NETHERITE_TOOLS));

    public static final Item NETHERITE_HELMET = add(new ItemNetheriteGear.Armor("netherite_helmet", NETHERITE_ARMOR, 1, EntityEquipmentSlot.HEAD));
    public static final Item NETHERITE_CHESTPLATE = add(new ItemNetheriteGear.Armor("netherite_chestplate", NETHERITE_ARMOR, 1, EntityEquipmentSlot.CHEST));
    public static final Item NETHERITE_LEGGINGS = add(new ItemNetheriteGear.Armor("netherite_leggings", NETHERITE_ARMOR, 2, EntityEquipmentSlot.LEGS));
    public static final Item NETHERITE_BOOTS = add(new ItemNetheriteGear.Armor("netherite_boots", NETHERITE_ARMOR, 1, EntityEquipmentSlot.FEET));

    public static final Item WARPED_FUNGUS_ON_A_STICK = add(new ItemNetheriteGear.Simple("warped_fungus_on_a_stick").setMaxStackSize(1).setMaxDamage(100));
    public static final Item MUSIC_DISC_PIGSTEP = add(new ItemNetheriteGear.Disc("music_disc_pigstep", ModSounds.MUSIC_DISC_PIGSTEP));
    public static final Item CRIMSON_DOOR_ITEM = add(new net.minecraft.item.ItemDoor(ModBlocks.CRIMSON_DOOR) {{ setRegistryName(NetherUpdateMod.id("crimson_door")); setTranslationKey(NetherUpdateMod.MOD_ID + ".crimson_door"); setCreativeTab(NetherUpdateMod.TAB); }});
    public static final Item WARPED_DOOR_ITEM = add(new net.minecraft.item.ItemDoor(ModBlocks.WARPED_DOOR) {{ setRegistryName(NetherUpdateMod.id("warped_door")); setTranslationKey(NetherUpdateMod.MOD_ID + ".warped_door"); setCreativeTab(NetherUpdateMod.TAB); }});

    static {
        NETHERITE_TOOLS.setRepairItem(new ItemStack(NETHERITE_INGOT));
        NETHERITE_ARMOR.setRepairItem(new ItemStack(NETHERITE_INGOT));
    }

    private ModItems() {}
    private static Item add(Item i) { ALL_ITEMS.add(i); return i; }

    public static boolean isFireproof(Item item) {
        return item == NETHERITE_SCRAP || item == NETHERITE_INGOT
                || item == NETHERITE_SWORD || item == NETHERITE_PICKAXE || item == NETHERITE_AXE
                || item == NETHERITE_SHOVEL || item == NETHERITE_HOE
                || item == NETHERITE_HELMET || item == NETHERITE_CHESTPLATE
                || item == NETHERITE_LEGGINGS || item == NETHERITE_BOOTS
                || item == Item.getItemFromBlock(ModBlocks.ANCIENT_DEBRIS)
                || item == Item.getItemFromBlock(ModBlocks.NETHERITE_BLOCK);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(ALL_ITEMS.toArray(new Item[0]));
    }
}
