package fr.frostbreker.netherite.block;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.state.IBlockState;

public class BlockStairs116 extends BlockStairs {
    public BlockStairs116(String name, IBlockState state) {
        super(state);
        this.setRegistryName(NetherUpdateMod.id(name));
        this.setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
        this.setCreativeTab(NetherUpdateMod.TAB);
        this.useNeighborBrightness = true;
    }
}
