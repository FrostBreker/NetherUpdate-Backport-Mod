package fr.frostbreker.netherite.block;

import fr.frostbreker.netherite.NetherUpdateMod;
import fr.frostbreker.netherite.init.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Random;

public class BlockNetherPlant extends BlockBush implements IGrowable {
    private final boolean isCrimsonFungus;
    private final boolean isWarpedFungus;

    public BlockNetherPlant(String name, boolean crimsonFungus, boolean warpedFungus) {
        this.isCrimsonFungus = crimsonFungus;
        this.isWarpedFungus = warpedFungus;
        this.setRegistryName(NetherUpdateMod.id(name));
        this.setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
        this.setCreativeTab(NetherUpdateMod.TAB);
        this.setSoundType(SoundType.PLANT);
    }

    @Override
    protected boolean canSustainBush(IBlockState state) {
        Block b = state.getBlock();
        return b == ModBlocks.CRIMSON_NYLIUM || b == ModBlocks.WARPED_NYLIUM
                || b == ModBlocks.SOUL_SOIL || b == Blocks.NETHERRACK
                || super.canSustainBush(state);
    }

    @Override
    public boolean canGrow(World worldIn, BlockPos pos, IBlockState state, boolean isClient) {
        return isCrimsonFungus || isWarpedFungus;
    }

    @Override
    public boolean canUseBonemeal(World worldIn, Random rand, BlockPos pos, IBlockState state) {
        return (isCrimsonFungus || isWarpedFungus) && rand.nextFloat() < 0.45F;
    }

    @Override
    public void grow(World world, Random rand, BlockPos pos, IBlockState state) {
        if (!isCrimsonFungus && !isWarpedFungus) return;
        Block stem = isCrimsonFungus ? ModBlocks.CRIMSON_STEM : ModBlocks.WARPED_STEM;
        Block wart = isCrimsonFungus ? Blocks.NETHER_WART_BLOCK : ModBlocks.WARPED_WART_BLOCK;
        generateHugeFungus(world, rand, pos, stem, wart);
    }

    public static void generateHugeFungus(World world, Random rand, BlockPos pos, Block stem, Block wart) {
        int height = 5 + rand.nextInt(5);
        world.setBlockToAir(pos);
        for (int y = 0; y < height; y++) {
            world.setBlockState(pos.up(y), stem.getDefaultState(), 2);
        }
        for (int dy = height - 3; dy <= height; dy++) {
            int radius = (dy == height) ? 1 : 2;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (Math.abs(dx) == radius && Math.abs(dz) == radius && rand.nextBoolean()) continue;
                    BlockPos p = pos.add(dx, dy, dz);
                    if (world.isAirBlock(p)) {
                        Block b = (dy == height - 2 && rand.nextInt(10) == 0) ? ModBlocks.SHROOMLIGHT : wart;
                        world.setBlockState(p, b.getDefaultState(), 2);
                    }
                }
            }
        }
    }
}
