package fr.frostbreker.netherite.block;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.block.BlockButtonWood;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public final class WoodBlockHelpers {
    private WoodBlockHelpers() {}

    public static class Fence extends BlockFence {
        public Fence(String name) {
            super(Material.WOOD, MapColor.NETHERRACK);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(2.0F);
            setResistance(3.0F);
            setSoundType(SoundType.WOOD);
        }
    }

    public static class FenceGate extends BlockFenceGate {
        public FenceGate(String name) {
            super(BlockPlanks.EnumType.DARK_OAK);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(2.0F);
            setResistance(3.0F);
            setSoundType(SoundType.WOOD);
        }
    }

    public static class Trapdoor extends BlockTrapDoor {
        public Trapdoor(String name) {
            super(Material.WOOD);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(3.0F);
            setSoundType(SoundType.WOOD);
        }
    }

    public static class PressurePlate extends BlockPressurePlate {
        public PressurePlate(String name) {
            super(Material.WOOD, Sensitivity.EVERYTHING);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(0.5F);
            setSoundType(SoundType.WOOD);
        }
    }

    public static class Button extends BlockButtonWood {
        public Button(String name) {
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(0.5F);
            setSoundType(SoundType.WOOD);
        }
    }
}
