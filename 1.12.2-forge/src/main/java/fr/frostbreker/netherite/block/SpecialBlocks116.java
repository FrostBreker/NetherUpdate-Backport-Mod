package fr.frostbreker.netherite.block;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.Random;

public final class SpecialBlocks116 {
    private SpecialBlocks116() {}

    public static class SoulTorch extends BlockTorch {
        public SoulTorch() {
            setRegistryName(NetherUpdateMod.id("soul_torch"));
            setTranslationKey(NetherUpdateMod.MOD_ID + ".soul_torch");
            setCreativeTab(NetherUpdateMod.TAB);
            setLightLevel(0.6667F);
            setSoundType(SoundType.WOOD);
        }
    }

    public static class SoulLantern extends Block {
        private static final AxisAlignedBB AABB = new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.6875, 0.5625, 0.6875);
        public SoulLantern() {
            super(Material.IRON);
            setRegistryName(NetherUpdateMod.id("soul_lantern"));
            setTranslationKey(NetherUpdateMod.MOD_ID + ".soul_lantern");
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(3.5F);
            setSoundType(SoundType.METAL);
            setLightLevel(0.6667F);
        }
        @Override public AxisAlignedBB getBoundingBox(IBlockState s, IBlockAccess w, BlockPos p) { return AABB; }
        @Override public boolean isOpaqueCube(IBlockState s) { return false; }
        @Override public boolean isFullCube(IBlockState s) { return false; }
        @SideOnly(Side.CLIENT) @Override public BlockRenderLayer getRenderLayer() { return BlockRenderLayer.CUTOUT; }
    }

    public static class Chain extends Block {
        private static final AxisAlignedBB AABB = new AxisAlignedBB(0.40625, 0.0, 0.40625, 0.59375, 1.0, 0.59375);
        public Chain() {
            super(Material.IRON);
            setRegistryName(NetherUpdateMod.id("chain"));
            setTranslationKey(NetherUpdateMod.MOD_ID + ".chain");
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(5.0F);
            setResistance(6.0F);
            setSoundType(SoundType.METAL);
        }
        @Override public AxisAlignedBB getBoundingBox(IBlockState s, IBlockAccess w, BlockPos p) { return AABB; }
        @Override public boolean isOpaqueCube(IBlockState s) { return false; }
        @Override public boolean isFullCube(IBlockState s) { return false; }
        @SideOnly(Side.CLIENT) @Override public BlockRenderLayer getRenderLayer() { return BlockRenderLayer.CUTOUT; }
    }

    public static class GoldDropOre extends BlockSimple116 {
        private final boolean gilded;
        public GoldDropOre(String name, boolean gilded) {
            super(name, Material.ROCK, SoundType.STONE, 3.0F, 3.0F, "pickaxe", 0, 0.0F);
            this.gilded = gilded;
        }
        @Override
        public Item getItemDropped(IBlockState state, Random rand, int fortune) {
            if (gilded && rand.nextInt(10) != 0) return Item.getItemFromBlock(this);
            return Items.GOLD_NUGGET;
        }
        @Override
        public int quantityDropped(Random rand) {
            return gilded ? 2 + rand.nextInt(4) : 2 + rand.nextInt(5);
        }
    }

    public static class Slab116 extends Block {
        private static final AxisAlignedBB BOTTOM_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);
        public Slab116(String name, Material mat, SoundType sound, float h, float r) {
            super(mat);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setSoundType(sound);
            setHardness(h);
            setResistance(r);
            this.useNeighborBrightness = true;
        }
        @Override public AxisAlignedBB getBoundingBox(IBlockState s, IBlockAccess w, BlockPos p) { return BOTTOM_AABB; }
        @Override public boolean isOpaqueCube(IBlockState s) { return false; }
        @Override public boolean isFullCube(IBlockState s) { return false; }
    }

    public static class Door116 extends net.minecraft.block.BlockDoor {
        private final java.util.function.Supplier<Item> doorItem;
        public Door116(String name, java.util.function.Supplier<Item> doorItem) {
            super(Material.WOOD);
            this.doorItem = doorItem;
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setHardness(3.0F);
            setSoundType(SoundType.WOOD);
        }
        @Override public Item getItemDropped(IBlockState state, Random rand, int fortune) {
            return state.getValue(HALF) == EnumDoorHalf.UPPER ? Items.AIR : doorItem.get();
        }
        @Override public ItemStack getItem(World worldIn, BlockPos pos, IBlockState state) { return new ItemStack(doorItem.get()); }
    }

    public static class Nylium extends BlockSimple116 implements net.minecraft.block.IGrowable {
        private final boolean warped;
        public Nylium(String name, boolean warped) {
            super(name, Material.ROCK, SoundType.STONE, 0.4F, 0.4F, "pickaxe", 0, 0.0F);
            this.warped = warped;
        }
        @Override
        public Item getItemDropped(IBlockState state, Random rand, int fortune) {
            return Item.getItemFromBlock(Blocks.NETHERRACK);
        }
        @Override public boolean canGrow(World w, BlockPos p, IBlockState s, boolean c) { return w.isAirBlock(p.up()); }
        @Override public boolean canUseBonemeal(World w, Random r, BlockPos p, IBlockState s) { return true; }
        @Override
        public void grow(World world, Random rand, BlockPos pos, IBlockState state) {
            for (int i = 0; i < 12; i++) {
                BlockPos t = pos.add(rand.nextInt(5) - 2, rand.nextInt(3) - 1, rand.nextInt(5) - 2);
                if (world.getBlockState(t).getBlock() == this && world.isAirBlock(t.up())) {
                    Block flora;
                    if (warped) {
                        int r = rand.nextInt(5);
                        flora = r == 0 ? fr.frostbreker.netherite.init.ModBlocks.WARPED_FUNGUS
                                : (r <= 2 ? fr.frostbreker.netherite.init.ModBlocks.WARPED_ROOTS
                                : fr.frostbreker.netherite.init.ModBlocks.NETHER_SPROUTS);
                    } else {
                        flora = rand.nextInt(4) == 0 ? fr.frostbreker.netherite.init.ModBlocks.CRIMSON_FUNGUS
                                : fr.frostbreker.netherite.init.ModBlocks.CRIMSON_ROOTS;
                    }
                    world.setBlockState(t.up(), flora.getDefaultState(), 2);
                }
            }
        }
    }

    public static class Lodestone extends BlockSimple116 {
        public Lodestone() {
            super("lodestone", Material.ROCK, SoundType.STONE, 3.5F, 3.5F, "pickaxe", 0, 0.0F);
        }
        @Override
        public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player,
                                        EnumHand hand, EnumFacing facing, float hx, float hy, float hz) {
            ItemStack held = player.getHeldItem(hand);
            if (held.getItem() == Items.COMPASS) {
                if (!world.isRemote) {
                    net.minecraft.nbt.NBTTagCompound tag = held.hasTagCompound() ? held.getTagCompound() : new net.minecraft.nbt.NBTTagCompound();
                    tag.setInteger("LodestoneX", pos.getX());
                    tag.setInteger("LodestoneY", pos.getY());
                    tag.setInteger("LodestoneZ", pos.getZ());
                    tag.setInteger("LodestoneDim", world.provider.getDimension());
                    held.setTagCompound(tag);
                    world.playSound(null, pos, SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.BLOCKS, 1.0F, 1.2F);
                    player.sendStatusMessage(new TextComponentString("Compass bound to Lodestone (" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + ")"), true);
                }
                return true;
            }
            return false;
        }
    }

    public static class Target extends BlockSimple116 {
        public static final PropertyInteger POWER = PropertyInteger.create("power", 0, 15);
        public Target() {
            super("target", Material.GRASS, SoundType.PLANT, 0.5F, 0.5F);
            setDefaultState(this.blockState.getBaseState().withProperty(POWER, 0));
        }
        @Override protected BlockStateContainer createBlockState() { return new BlockStateContainer(this, POWER); }
        @Override public IBlockState getStateFromMeta(int meta) { return getDefaultState().withProperty(POWER, meta & 15); }
        @Override public int getMetaFromState(IBlockState state) { return state.getValue(POWER); }
        @Override public boolean canProvidePower(IBlockState state) { return true; }
        @Override public int getWeakPower(IBlockState state, IBlockAccess w, BlockPos p, EnumFacing side) { return state.getValue(POWER); }
        public void trigger(World world, BlockPos pos, int strength) {
            int p = Math.max(1, Math.min(15, strength));
            world.setBlockState(pos, getDefaultState().withProperty(POWER, p), 3);
            world.notifyNeighborsOfStateChange(pos, this, false);
            world.scheduleUpdate(pos, this, 20);
        }
        @Override
        public void updateTick(World world, BlockPos pos, IBlockState state, Random rand) {
            if (state.getValue(POWER) > 0) {
                world.setBlockState(pos, state.withProperty(POWER, 0), 3);
                world.notifyNeighborsOfStateChange(pos, this, false);
            }
        }
    }

    public static class NetherVine extends Block {
        private static final AxisAlignedBB AABB = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 0.75);
        public NetherVine(String name) {
            super(Material.PLANTS);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(0.0F);
            setSoundType(SoundType.PLANT);
        }
        @Override public AxisAlignedBB getBoundingBox(IBlockState s, IBlockAccess w, BlockPos p) { return AABB; }
        @Override public AxisAlignedBB getCollisionBoundingBox(IBlockState s, IBlockAccess w, BlockPos p) { return NULL_AABB; }
        @Override public boolean isOpaqueCube(IBlockState s) { return false; }
        @Override public boolean isFullCube(IBlockState s) { return false; }
        @Override public boolean isLadder(IBlockState s, IBlockAccess w, BlockPos p, net.minecraft.entity.EntityLivingBase e) { return true; }
        @SideOnly(Side.CLIENT) @Override public BlockRenderLayer getRenderLayer() { return BlockRenderLayer.CUTOUT; }
    }

    public static class RespawnAnchor extends Block {
        public static final PropertyInteger CHARGES = PropertyInteger.create("charges", 0, 4);

        public RespawnAnchor() {
            super(Material.ROCK);
            setRegistryName(NetherUpdateMod.id("respawn_anchor"));
            setTranslationKey(NetherUpdateMod.MOD_ID + ".respawn_anchor");
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(50.0F);
            setResistance(1200.0F);
            setHarvestLevel("pickaxe", 3);
            setSoundType(SoundType.STONE);
            setDefaultState(this.blockState.getBaseState().withProperty(CHARGES, 0));
        }

        @Override protected BlockStateContainer createBlockState() { return new BlockStateContainer(this, CHARGES); }
        @Override public IBlockState getStateFromMeta(int meta) { return getDefaultState().withProperty(CHARGES, Math.min(4, Math.max(0, meta))); }
        @Override public int getMetaFromState(IBlockState state) { return state.getValue(CHARGES); }
        @Override public int getLightValue(IBlockState state, IBlockAccess world, BlockPos pos) {
            int c = state.getValue(CHARGES);
            return c == 0 ? 0 : Math.min(15, 3 + c * 3);
        }

        @Override
        public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player,
                                        EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
            ItemStack held = player.getHeldItem(hand);
            int charges = state.getValue(CHARGES);
            if (held.getItem() == Item.getItemFromBlock(Blocks.GLOWSTONE) && charges < 4) {
                if (!world.isRemote) {
                    world.setBlockState(pos, state.withProperty(CHARGES, charges + 1), 3);
                    if (!player.capabilities.isCreativeMode) held.shrink(1);
                    world.playSound(null, pos, SoundEvents.BLOCK_GLASS_PLACE, SoundCategory.BLOCKS, 1.0F, 1.2F);
                }
                return true;
            }
            if (charges > 0 && !world.isRemote) {
                if (world.provider.getDimension() != -1) {
                    world.setBlockToAir(pos);
                    world.newExplosion(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 5.0F, true, true);
                } else {
                    player.setSpawnChunk(pos.up(), true, -1);
                    player.sendStatusMessage(new TextComponentString("Respawn point set in the Nether!"), true);
                    world.playSound(null, pos, SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.BLOCKS, 1.0F, 0.8F);
                }
                return true;
            }
            return false;
        }
    }
}
