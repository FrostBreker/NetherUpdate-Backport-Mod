package fr.frostbreker.netherite.block;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

public class BlockSimple116 extends Block {
    public BlockSimple116(String name, Material mat, SoundType sound, float hardness, float resistance) {
        this(name, mat, sound, hardness, resistance, null, -1, 0.0F);
    }

    public BlockSimple116(String name, Material mat, SoundType sound, float hardness, float resistance,
                          String toolClass, int harvestLevel, float lightLevel) {
        super(mat);
        this.setRegistryName(NetherUpdateMod.id(name));
        this.setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
        this.setCreativeTab(NetherUpdateMod.TAB);
        this.setSoundType(sound);
        this.setHardness(hardness);
        this.setResistance(resistance);
        if (toolClass != null && harvestLevel >= 0) {
            this.setHarvestLevel(toolClass, harvestLevel);
        }
        if (lightLevel > 0.0F) {
            this.setLightLevel(lightLevel);
        }
    }
}
