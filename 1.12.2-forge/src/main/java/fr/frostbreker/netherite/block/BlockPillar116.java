package fr.frostbreker.netherite.block;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;

public class BlockPillar116 extends BlockRotatedPillar {
    public BlockPillar116(String name, Material mat, SoundType sound, float hardness, float resistance) {
        super(mat);
        this.setRegistryName(NetherUpdateMod.id(name));
        this.setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
        this.setCreativeTab(NetherUpdateMod.TAB);
        this.setSoundType(sound);
        this.setHardness(hardness);
        this.setResistance(resistance);
        this.setDefaultState(this.blockState.getBaseState().withProperty(AXIS, EnumFacing.Axis.Y));
    }
}
