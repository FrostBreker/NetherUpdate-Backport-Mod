package fr.frostbreker.netherite.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fr.frostbreker.netherite.NetherUpdateMod;
import fr.frostbreker.netherite.init.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockButtonWood;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import java.util.List;
import java.util.Random;

public final class Blocks116 {
    private Blocks116() {}

    public static class Simple extends Block {
        public Simple(String name, Material mat, Block.SoundType sound, float hardness, float resistance,
                      String tool, int level, float light) {
            super(mat);
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setBlockTextureName(NetherUpdateMod.MOD_ID + ":" + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setStepSound(sound);
            setHardness(hardness);
            setResistance(resistance);
            if (tool != null && level >= 0) setHarvestLevel(tool, level);
            if (light > 0.0F) setLightLevel(light);
        }
    }

    public static class TopSideBottom extends Simple {
        private final String topTex, sideTex, botTex;
        @SideOnly(Side.CLIENT) private IIcon topIcon, sideIcon, botIcon;

        public TopSideBottom(String name, Material mat, Block.SoundType sound, float h, float r,
                             String tool, int lvl, float light, String topTex, String sideTex, String botTex) {
            super(name, mat, sound, h, r, tool, lvl, light);
            this.topTex = topTex;
            this.sideTex = sideTex;
            this.botTex = botTex;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public void registerBlockIcons(IIconRegister reg) {
            this.topIcon = reg.registerIcon(topTex);
            this.sideIcon = reg.registerIcon(sideTex);
            this.botIcon = reg.registerIcon(botTex);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public IIcon getIcon(int side, int meta) {
            if (side == 1) return topIcon;
            if (side == 0) return botIcon;
            return sideIcon;
        }
    }

    public static class Pillar extends BlockRotatedPillar {
        private final String topTex, sideTex;
        @SideOnly(Side.CLIENT) private IIcon topIcon, sideIcon;

        public Pillar(String name, Material mat, Block.SoundType sound, float h, float r, String topTex, String sideTex) {
            super(mat);
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setStepSound(sound);
            setHardness(h);
            setResistance(r);
            this.topTex = topTex;
            this.sideTex = sideTex;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public void registerBlockIcons(IIconRegister reg) {
            this.topIcon = reg.registerIcon(topTex);
            this.sideIcon = reg.registerIcon(sideTex);
        }

        @SideOnly(Side.CLIENT) @Override protected IIcon getSideIcon(int meta) { return sideIcon; }
        @SideOnly(Side.CLIENT) @Override protected IIcon getTopIcon(int meta) { return topIcon; }
    }

    public static class Stairs extends BlockStairs {
        public Stairs(String name, Block base) {
            super(base, 0);
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            useNeighborBrightness = true;
        }
    }

    public static class Wall extends BlockWall {
        private final Block base;
        public Wall(String name, Block base) {
            super(base);
            this.base = base;
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
        }
        @SideOnly(Side.CLIENT) @Override public IIcon getIcon(int side, int meta) { return base.getIcon(side, 0); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        @SideOnly(Side.CLIENT) @Override public void getSubBlocks(Item item, CreativeTabs tab, List list) { list.add(new ItemStack(item, 1, 0)); }
    }

    public static class Fence extends BlockFence {
        public Fence(String name, String tex) {
            super(NetherUpdateMod.MOD_ID + ":" + tex, Material.wood);
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(2.0F);
            setResistance(3.0F);
            setStepSound(soundTypeWood);
        }
    }

    public static class Gate extends BlockFenceGate {
        private final Block base;
        public Gate(String name, Block base) {
            this.base = base;
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(2.0F);
            setResistance(3.0F);
            setStepSound(soundTypeWood);
        }
        @SideOnly(Side.CLIENT) @Override public IIcon getIcon(int side, int meta) { return base.getIcon(side, 0); }
    }

    public static class Trapdoor extends BlockTrapDoor {
        public Trapdoor(String name) {
            super(Material.wood);
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setBlockTextureName(NetherUpdateMod.MOD_ID + ":" + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(3.0F);
            setStepSound(soundTypeWood);
        }
    }

    public static class Plate extends BlockPressurePlate {
        public Plate(String name, String tex) {
            super(NetherUpdateMod.MOD_ID + ":" + tex, Material.wood, Sensitivity.everything);
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(0.5F);
            setStepSound(soundTypeWood);
        }
    }

    public static class Button extends BlockButtonWood {
        private final Block base;
        public Button(String name, Block base) {
            this.base = base;
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setHardness(0.5F);
            setStepSound(soundTypeWood);
        }
        @SideOnly(Side.CLIENT) @Override public IIcon getIcon(int side, int meta) { return base.getIcon(side, 0); }
    }

    public static class Plant extends BlockBush {
        public Plant(String name) {
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setBlockTextureName(NetherUpdateMod.MOD_ID + ":" + name);
            setCreativeTab(NetherUpdateMod.TAB);
            setStepSound(soundTypeGrass);
        }

        @Override
        protected boolean canPlaceBlockOn(Block b) {
            return b == ModBlocks.CRIMSON_NYLIUM || b == ModBlocks.WARPED_NYLIUM
                    || b == ModBlocks.SOUL_SOIL || b == Blocks.netherrack || super.canPlaceBlockOn(b);
        }
    }

    public static class SoulTorch extends BlockTorch {
        public SoulTorch() {
            setBlockName(NetherUpdateMod.MOD_ID + ".soul_torch");
            setBlockTextureName(NetherUpdateMod.MOD_ID + ":soul_torch");
            setCreativeTab(NetherUpdateMod.TAB);
            setLightLevel(0.6667F);
            setStepSound(soundTypeWood);
        }
    }

    /**
     * Nether gold ore: 2-6 nuggets with the ore_drops fortune bonus, 0-1 XP.
     * Gilded blackstone: gold nuggets 2-5 with chance 10 / 14.3 / 25 / 100 % by fortune level, else itself.
     */
    public static class GoldOre extends Simple {
        private static final float[] GILDED_CHANCE = {0.1F, 0.14285715F, 0.25F, 1.0F};
        private final boolean gilded;
        public GoldOre(String name, boolean gilded) {
            super(name, Material.rock, soundTypeStone, gilded ? 1.5F : 3.0F, gilded ? 6.0F : 3.0F, "pickaxe", 0, 0.0F);
            this.gilded = gilded;
        }
        @Override
        public java.util.ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int meta, int fortune) {
            java.util.ArrayList<ItemStack> drops = new java.util.ArrayList<ItemStack>();
            Random rand = world.rand;
            if (gilded) {
                if (rand.nextFloat() < GILDED_CHANCE[Math.min(Math.max(fortune, 0), 3)]) {
                    drops.add(new ItemStack(Items.gold_nugget, 2 + rand.nextInt(4)));
                } else {
                    drops.add(new ItemStack(this));
                }
                return drops;
            }
            int count = 2 + rand.nextInt(5);
            if (fortune > 0) {
                int bonus = rand.nextInt(fortune + 2) - 1;
                if (bonus < 0) bonus = 0;
                count *= bonus + 1;
            }
            drops.add(new ItemStack(Items.gold_nugget, count));
            return drops;
        }
        @Override
        public int getExpDrop(IBlockAccess world, int meta, int fortune) {
            return gilded ? 0 : new Random().nextInt(2);
        }
        @Override
        public boolean canSilkHarvest(World world, EntityPlayer player, int x, int y, int z, int meta) { return true; }
    }

    public static class Nylium extends TopSideBottom implements net.minecraft.block.IGrowable {
        private final boolean warped;
        public Nylium(String name, boolean warped, String topTex, String sideTex) {
            super(name, Material.rock, soundTypeStone, 0.4F, 0.4F, "pickaxe", 0, 0.0F, topTex, sideTex, "netherrack");
            this.warped = warped;
        }
        @Override public Item getItemDropped(int meta, Random rand, int fortune) { return Item.getItemFromBlock(Blocks.netherrack); }
        @Override public boolean func_149851_a(World w, int x, int y, int z, boolean isClient) { return w.isAirBlock(x, y + 1, z); }
        @Override public boolean func_149852_a(World w, Random r, int x, int y, int z) { return true; }
        @Override
        public void func_149853_b(World world, Random rand, int x, int y, int z) {
            for (int i = 0; i < 12; i++) {
                int tx = x + rand.nextInt(5) - 2, ty = y + rand.nextInt(3) - 1, tz = z + rand.nextInt(5) - 2;
                if (world.getBlock(tx, ty, tz) == this && world.isAirBlock(tx, ty + 1, tz)) {
                    Block flora = warped
                            ? (rand.nextInt(4) == 0 ? ModBlocks.WARPED_FUNGUS : ModBlocks.WARPED_ROOTS)
                            : (rand.nextInt(4) == 0 ? ModBlocks.CRIMSON_FUNGUS : ModBlocks.CRIMSON_ROOTS);
                    world.setBlock(tx, ty + 1, tz, flora, 0, 2);
                }
            }
        }
    }

    public static class Vine extends Plant {
        public Vine(String name) { super(name); }
        @Override public boolean isLadder(IBlockAccess w, int x, int y, int z, net.minecraft.entity.EntityLivingBase e) { return true; }
    }

    public static class Lodestone extends TopSideBottom {
        public Lodestone(String topTex, String sideTex) {
            super("lodestone", Material.rock, soundTypeStone, 3.5F, 3.5F, "pickaxe", 0, 0.0F, topTex, sideTex, topTex);
        }
        @Override
        public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hx, float hy, float hz) {
            ItemStack held = player.getCurrentEquippedItem();
            if (held != null && held.getItem() == Items.compass) {
                if (!world.isRemote) {
                    if (held.stackTagCompound == null) held.stackTagCompound = new net.minecraft.nbt.NBTTagCompound();
                    held.stackTagCompound.setInteger("LodestoneX", x);
                    held.stackTagCompound.setInteger("LodestoneY", y);
                    held.stackTagCompound.setInteger("LodestoneZ", z);
                    player.addChatMessage(new ChatComponentText("Compass bound to Lodestone (" + x + ", " + y + ", " + z + ")"));
                }
                return true;
            }
            return false;
        }
    }

    public static class Target extends TopSideBottom {
        public Target(String topTex, String sideTex) {
            super("target", Material.grass, soundTypeGrass, 0.5F, 0.5F, null, -1, 0.0F, topTex, sideTex, topTex);
        }
        @Override public boolean canProvidePower() { return true; }
        @Override public int isProvidingWeakPower(IBlockAccess w, int x, int y, int z, int side) { return w.getBlockMetadata(x, y, z); }
        @Override
        public void onEntityCollidedWithBlock(World world, int x, int y, int z, net.minecraft.entity.Entity entity) {
            if (!world.isRemote && entity instanceof net.minecraft.entity.projectile.EntityArrow) {
                world.setBlockMetadataWithNotify(x, y, z, 15, 3);
                world.notifyBlocksOfNeighborChange(x, y, z, this);
                world.scheduleBlockUpdate(x, y, z, this, 20);
            }
        }
        @Override
        public void updateTick(World world, int x, int y, int z, Random rand) {
            if (world.getBlockMetadata(x, y, z) > 0) {
                world.setBlockMetadataWithNotify(x, y, z, 0, 3);
                world.notifyBlocksOfNeighborChange(x, y, z, this);
            }
        }
    }

    /** Vanilla-style slab. Metadata: 0 bottom, 1 top, 2 double. */
    public static class Slab extends Simple {
        public Slab(String name, Material mat, Block.SoundType sound, float h, float r, String tex) {
            super(name, mat, sound, h, r, mat == Material.rock ? "pickaxe" : null, mat == Material.rock ? 0 : -1, 0.0F);
            setBlockTextureName(NetherUpdateMod.MOD_ID + ":" + tex);
            setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
            setLightOpacity(255);
            useNeighborBrightness = true;
        }
        @Override public boolean isOpaqueCube() { return false; }
        @Override public boolean renderAsNormalBlock() { return false; }
        @Override
        public void setBlockBoundsBasedOnState(IBlockAccess w, int x, int y, int z) {
            int m = w.getBlockMetadata(x, y, z);
            if (m == 2) setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            else if (m == 1) setBlockBounds(0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F);
            else setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
        }
        @Override public void setBlockBoundsForItemRender() { setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F); }
        @Override
        @SuppressWarnings({"rawtypes"})
        public void addCollisionBoxesToList(World w, int x, int y, int z, net.minecraft.util.AxisAlignedBB mask, List list, net.minecraft.entity.Entity e) {
            setBlockBoundsBasedOnState(w, x, y, z);
            super.addCollisionBoxesToList(w, x, y, z, mask, list, e);
        }
        @Override
        public int onBlockPlaced(World w, int x, int y, int z, int side, float hx, float hy, float hz, int meta) {
            return (side == 0 || (side != 1 && hy > 0.5F)) ? 1 : 0;
        }
        /** Double slabs drop two slabs, like the vanilla loot table. */
        @Override public int quantityDropped(int meta, int fortune, Random r) { return meta == 2 ? 2 : 1; }
        @Override public int damageDropped(int meta) { return 0; }
        @Override public int getDamageValue(World w, int x, int y, int z) { return 0; }
        @Override public boolean canSilkHarvest(World w, EntityPlayer p, int x, int y, int z, int meta) { return false; }
        @Override
        public boolean isSideSolid(IBlockAccess w, int x, int y, int z, net.minecraftforge.common.util.ForgeDirection side) {
            int m = w.getBlockMetadata(x, y, z);
            return m == 2 || (m == 0 && side == net.minecraftforge.common.util.ForgeDirection.DOWN)
                    || (m == 1 && side == net.minecraftforge.common.util.ForgeDirection.UP);
        }
    }

    /** Slab item: clicking a single slab of the same kind turns it into a double slab. */
    public static class SlabItem extends net.minecraft.item.ItemBlock {
        public SlabItem(Block block) { super(block); }

        private boolean canMerge(World w, int x, int y, int z, int side, boolean clickedFace) {
            if (w.getBlock(x, y, z) != this.field_150939_a) return false;
            int m = w.getBlockMetadata(x, y, z);
            if (m == 2) return false;
            return !clickedFace || (side == 1 && m == 0) || (side == 0 && m == 1);
        }

        @Override
        public boolean onItemUse(ItemStack stack, EntityPlayer player, World w, int x, int y, int z, int side, float hx, float hy, float hz) {
            if (stack.stackSize == 0 || !player.canPlayerEdit(x, y, z, side, stack)) return false;
            if (canMerge(w, x, y, z, side, true) && merge(w, x, y, z, stack, player)) return true;
            int ox = x + net.minecraft.util.Facing.offsetsXForSide[side];
            int oy = y + net.minecraft.util.Facing.offsetsYForSide[side];
            int oz = z + net.minecraft.util.Facing.offsetsZForSide[side];
            if (canMerge(w, ox, oy, oz, side, false) && merge(w, ox, oy, oz, stack, player)) return true;
            return super.onItemUse(stack, player, w, x, y, z, side, hx, hy, hz);
        }

        private boolean merge(World w, int x, int y, int z, ItemStack stack, EntityPlayer player) {
            if (!w.checkNoEntityCollision(net.minecraft.util.AxisAlignedBB.getBoundingBox(x, y, z, x + 1, y + 1, z + 1))) return false;
            if (w.setBlockMetadataWithNotify(x, y, z, 2, 3)) {
                Block.SoundType st = this.field_150939_a.stepSound;
                w.playSoundEffect(x + 0.5D, y + 0.5D, z + 0.5D, st.func_150496_b(), (st.getVolume() + 1.0F) / 2.0F, st.getPitch() * 0.8F);
                if (!player.capabilities.isCreativeMode) stack.stackSize--;
            }
            return true;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean func_150936_a(World w, int x, int y, int z, int side, EntityPlayer p, ItemStack s) {
            int ox = x + net.minecraft.util.Facing.offsetsXForSide[side];
            int oy = y + net.minecraft.util.Facing.offsetsYForSide[side];
            int oz = z + net.minecraft.util.Facing.offsetsZForSide[side];
            if (canMerge(w, x, y, z, side, true) || canMerge(w, ox, oy, oz, side, false)) return true;
            return super.func_150936_a(w, x, y, z, side, p, s);
        }
    }

    public static class Door extends net.minecraft.block.BlockDoor {
        private final String texName;
        public Door(String name) {
            super(Material.wood);
            this.texName = NetherUpdateMod.MOD_ID + ":" + name;
            setBlockName(NetherUpdateMod.MOD_ID + "." + name);
            setBlockTextureName(this.texName);
            setHardness(3.0F);
            setStepSound(soundTypeWood);
        }
    }

    public static class SoulLantern extends Simple {
        public SoulLantern() {
            super("soul_lantern", Material.iron, soundTypeMetal, 3.5F, 3.5F, "pickaxe", 0, 0.6667F);
            setBlockBounds(0.3125F, 0.0F, 0.3125F, 0.6875F, 0.5625F, 0.6875F);
        }
        @Override public boolean isOpaqueCube() { return false; }
        @Override public boolean renderAsNormalBlock() { return false; }
    }

    public static class Chain extends Simple {
        public Chain() {
            super("chain", Material.iron, soundTypeMetal, 5.0F, 6.0F, "pickaxe", 0, 0.0F);
            setBlockBounds(0.40625F, 0.0F, 0.40625F, 0.59375F, 1.0F, 0.59375F);
        }
        @Override public boolean isOpaqueCube() { return false; }
        @Override public boolean renderAsNormalBlock() { return false; }
        @Override public int getRenderType() { return 1; }
    }

    public static class RespawnAnchor extends TopSideBottom {
        public RespawnAnchor() {
            super("respawn_anchor", Material.rock, soundTypeStone, 50.0F, 1200.0F, "pickaxe", 3, 0.0F,
                    NetherUpdateMod.MOD_ID + ":respawn_anchor_top",
                    NetherUpdateMod.MOD_ID + ":respawn_anchor_side0",
                    NetherUpdateMod.MOD_ID + ":respawn_anchor_bottom");
        }

        @Override
        public int getLightValue(IBlockAccess world, int x, int y, int z) {
            int c = world.getBlockMetadata(x, y, z);
            // Vanilla: floor(charges / 4 * 15) -> 0, 3, 7, 11, 15
            return c * 15 / 4;
        }

        @Override
        public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hx, float hy, float hz) {
            ItemStack held = player.getCurrentEquippedItem();
            int charges = world.getBlockMetadata(x, y, z);
            if (held != null && held.getItem() == Item.getItemFromBlock(Blocks.glowstone) && charges < 4) {
                if (!world.isRemote) {
                    world.setBlockMetadataWithNotify(x, y, z, charges + 1, 3);
                    if (!player.capabilities.isCreativeMode) held.stackSize--;
                }
                return true;
            }
            if (charges > 0 && !world.isRemote) {
                if (world.provider.dimensionId != -1) {
                    world.setBlockToAir(x, y, z);
                    world.newExplosion(null, x + 0.5, y + 0.5, z + 0.5, 5.0F, true, true);
                } else {
                    player.setSpawnChunk(new ChunkCoordinates(x, y + 1, z), true, -1);
                    player.addChatMessage(new ChatComponentText("Respawn point set in the Nether!"));
                }
                return true;
            }
            return false;
        }
    }
}
