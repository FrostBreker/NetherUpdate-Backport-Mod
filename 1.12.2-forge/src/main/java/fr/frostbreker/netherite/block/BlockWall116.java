package fr.frostbreker.netherite.block;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.block.Block;
import net.minecraft.block.BlockWall;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class BlockWall116 extends BlockWall {
    public BlockWall116(String name, Block modelBlock) {
        super(modelBlock);
        this.setRegistryName(NetherUpdateMod.id(name));
        this.setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
        this.setCreativeTab(NetherUpdateMod.TAB);
    }

    @Override
    public void getSubBlocks(CreativeTabs itemIn, NonNullList<ItemStack> items) {
        items.add(new ItemStack(this, 1, 0));
    }
}
