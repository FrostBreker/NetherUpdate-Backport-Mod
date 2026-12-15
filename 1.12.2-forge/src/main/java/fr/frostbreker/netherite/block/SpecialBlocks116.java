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

    /**
     * Nether gold ore: 2-6 nuggets with the ore_drops fortune bonus, 0-1 XP.
     * Gilded blackstone: gold nuggets 2-5 with chance 10 / 14.3 / 25 / 100 % by fortune level, else itself.
     * Silk touch always gives the block.
     */
    public static class GoldDropOre extends BlockSimple116 {
        private static final float[] GILDED_CHANCE = {0.1F, 0.14285715F, 0.25F, 1.0F};
        private final boolean gilded;
        public GoldDropOre(String name, boolean gilded) {
            super(name, Material.ROCK, SoundType.STONE, gilded ? 1.5F : 3.0F, gilded ? 6.0F : 3.0F, "pickaxe", 0, 0.0F);
            this.gilded = gilded;
        }
        @Override
        public void getDrops(net.minecraft.util.NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
            Random rand = world instanceof World ? ((World) world).rand : RANDOM;
            if (gilded) {
                if (rand.nextFloat() < GILDED_CHANCE[Math.min(Math.max(fortune, 0), 3)]) {
                    drops.add(new ItemStack(Items.GOLD_NUGGET, 2 + rand.nextInt(4)));
                } else {
                    drops.add(new ItemStack(this));
                }
                return;
            }
            int count = 2 + rand.nextInt(5);
            if (fortune > 0) {
                int bonus = rand.nextInt(fortune + 2) - 1;
                if (bonus < 0) bonus = 0;
                count *= bonus + 1;
            }
            drops.add(new ItemStack(Items.GOLD_NUGGET, count));
        }
        @Override
        public int getExpDrop(IBlockState state, IBlockAccess world, BlockPos pos, int fortune) {
            if (gilded) return 0;
            Random rand = world instanceof World ? ((World) world).rand : RANDOM;
            return rand.nextInt(2);
        }
        @Override public boolean canSilkHarvest(World w, BlockPos p, IBlockState s, EntityPlayer pl) { return true; }
    }

    /** Vanilla-style slab: bottom, top and double states in one block, like 1.16. */
    public static class Slab116 extends Block {
        public enum Type implements net.minecraft.util.IStringSerializable {
            BOTTOM("bottom"), TOP("top"), DOUBLE("double");
            private final String name;
            Type(String name) { this.name = name; }
            @Override public String getName() { return name; }
            @Override public String toString() { return name; }
        }
        public static final net.minecraft.block.properties.PropertyEnum<Type> TYPE =
                net.minecraft.block.properties.PropertyEnum.create("type", Type.class);
        private static final AxisAlignedBB BOTTOM_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);
        private static final AxisAlignedBB TOP_AABB = new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0);

        public Slab116(String name, Material mat, SoundType sound, float h, float r) {
            super(mat);
            setRegistryName(NetherUpdateMod.id(name));
            setTranslationKey(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setSoundType(sound);
            setHardness(h);
            setResistance(r);
            setLightOpacity(255);
            if (mat == Material.ROCK) setHarvestLevel("pickaxe", 0);
            this.useNeighborBrightness = true;
            setDefaultState(this.blockState.getBaseState().withProperty(TYPE, Type.BOTTOM));
        }
        @Override protected BlockStateContainer createBlockState() { return new BlockStateContainer(this, TYPE); }
        @Override public IBlockState getStateFromMeta(int meta) { return getDefaultState().withProperty(TYPE, Type.values()[Math.min(2, meta & 3)]); }
        @Override public int getMetaFromState(IBlockState state) { return state.getValue(TYPE).ordinal(); }
        @Override public AxisAlignedBB getBoundingBox(IBlockState s, IBlockAccess w, BlockPos p) {
            Type t = s.getValue(TYPE);
            return t == Type.DOUBLE ? FULL_BLOCK_AABB : (t == Type.TOP ? TOP_AABB : BOTTOM_AABB);
        }
        @Override public boolean isOpaqueCube(IBlockState s) { return s.getValue(TYPE) == Type.DOUBLE; }
        @Override public boolean isFullCube(IBlockState s) { return s.getValue(TYPE) == Type.DOUBLE; }
        @Override public boolean isTopSolid(IBlockState s) { return s.getValue(TYPE) != Type.BOTTOM; }
        @Override public net.minecraft.block.state.BlockFaceShape getBlockFaceShape(IBlockAccess w, IBlockState s, BlockPos p, EnumFacing f) {
            Type t = s.getValue(TYPE);
            if (t == Type.DOUBLE || (t == Type.BOTTOM && f == EnumFacing.DOWN) || (t == Type.TOP && f == EnumFacing.UP)) {
                return net.minecraft.block.state.BlockFaceShape.SOLID;
            }
            return net.minecraft.block.state.BlockFaceShape.UNDEFINED;
        }
        @Override public boolean doesSideBlockRendering(IBlockState s, IBlockAccess w, BlockPos p, EnumFacing f) {
            Type t = s.getValue(TYPE);
            return t == Type.DOUBLE || (t == Type.BOTTOM && f == EnumFacing.DOWN) || (t == Type.TOP && f == EnumFacing.UP);
        }
        @Override public boolean isSideSolid(IBlockState s, IBlockAccess w, BlockPos p, EnumFacing f) { return doesSideBlockRendering(s, w, p, f); }
        @Override
        public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ,
                                                int meta, net.minecraft.entity.EntityLivingBase placer, EnumHand hand) {
            boolean top = facing == EnumFacing.DOWN || (facing != EnumFacing.UP && hitY > 0.5F);
            return getDefaultState().withProperty(TYPE, top ? Type.TOP : Type.BOTTOM);
        }
        /** Double slabs drop two slabs, like the vanilla loot table (set_count 2 when type=double). */
        @Override public int quantityDropped(IBlockState state, int fortune, Random random) { return state.getValue(TYPE) == Type.DOUBLE ? 2 : 1; }
        @Override public int damageDropped(IBlockState state) { return 0; }
        @Override public boolean canSilkHarvest(World w, BlockPos p, IBlockState s, EntityPlayer pl) { return false; }
        @Override public ItemStack getPickBlock(IBlockState s, net.minecraft.util.math.RayTraceResult t, World w, BlockPos p, EntityPlayer pl) { return new ItemStack(this); }
    }

    /** Slab item: clicking a single slab of the same kind turns it into a double slab. */
    public static class SlabItem extends net.minecraft.item.ItemBlock {
        public SlabItem(Block block) { super(block); }

        private boolean canMerge(IBlockState s, EnumFacing facing, boolean clickedFace) {
            if (s.getBlock() != this.block) return false;
            Slab116.Type t = s.getValue(Slab116.TYPE);
            if (t == Slab116.Type.DOUBLE) return false;
            if (!clickedFace) return true;
            return (facing == EnumFacing.UP && t == Slab116.Type.BOTTOM) || (facing == EnumFacing.DOWN && t == Slab116.Type.TOP);
        }

        @Override
        public net.minecraft.util.EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand,
                                                              EnumFacing facing, float hitX, float hitY, float hitZ) {
            ItemStack stack = player.getHeldItem(hand);
            if (!stack.isEmpty() && player.canPlayerEdit(pos.offset(facing), facing, stack)) {
                if (canMerge(world.getBlockState(pos), facing, true) && merge(world, pos, stack, player)) {
                    return net.minecraft.util.EnumActionResult.SUCCESS;
                }
                BlockPos off = pos.offset(facing);
                if (canMerge(world.getBlockState(off), facing, false) && merge(world, off, stack, player)) {
                    return net.minecraft.util.EnumActionResult.SUCCESS;
                }
            }
            return super.onItemUse(player, world, pos, hand, facing, hitX, hitY, hitZ);
        }

        private boolean merge(World world, BlockPos pos, ItemStack stack, EntityPlayer player) {
            IBlockState d = this.block.getDefaultState().withProperty(Slab116.TYPE, Slab116.Type.DOUBLE);
            AxisAlignedBB bb = d.getCollisionBoundingBox(world, pos);
            if (bb != Block.NULL_AABB && !world.checkNoEntityCollision(bb.offset(pos))) return false;
            if (world.setBlockState(pos, d, 11)) {
                SoundType st = this.block.getSoundType(d, world, pos, player);
                world.playSound(player, pos, st.getPlaceSound(), SoundCategory.BLOCKS, (st.getVolume() + 1.0F) / 2.0F, st.getPitch() * 0.8F);
                if (!player.capabilities.isCreativeMode) stack.shrink(1);
            }
            return true;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean canPlaceBlockOnSide(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack) {
            if (canMerge(world.getBlockState(pos), side, true) || canMerge(world.getBlockState(pos.offset(side)), side, false)) return true;
            return super.canPlaceBlockOnSide(world, pos, side, player, stack);
        }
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
            // Vanilla: floor(charges / 4 * 15) -> 0, 3, 7, 11, 15
            return c * 15 / 4;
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
