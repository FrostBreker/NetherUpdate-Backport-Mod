package fr.frostbreker.netherite.event;

import fr.frostbreker.netherite.NetherUpdateMod;
import fr.frostbreker.netherite.enchantment.EnchantmentSoulSpeed;
import fr.frostbreker.netherite.init.ModBlocks;
import fr.frostbreker.netherite.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemAxe;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod.EventBusSubscriber(modid = NetherUpdateMod.MOD_ID)
public final class ModEvents {
    private ModEvents() {}

    @SubscribeEvent
    public static void onAxeStrip(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getItemStack().getItem() instanceof ItemAxe)) return;
        World world = event.getWorld();
        BlockPos pos = event.getPos();
        IBlockState state = world.getBlockState(pos);
        Block b = state.getBlock();
        Block stripped = null;
        if (b == ModBlocks.CRIMSON_STEM) stripped = ModBlocks.STRIPPED_CRIMSON_STEM;
        else if (b == ModBlocks.CRIMSON_HYPHAE) stripped = ModBlocks.STRIPPED_CRIMSON_HYPHAE;
        else if (b == ModBlocks.WARPED_STEM) stripped = ModBlocks.STRIPPED_WARPED_STEM;
        else if (b == ModBlocks.WARPED_HYPHAE) stripped = ModBlocks.STRIPPED_WARPED_HYPHAE;

        if (stripped != null) {
            if (!world.isRemote) {
                int meta = b.getMetaFromState(state);
                world.setBlockState(pos, stripped.getStateFromMeta(meta), 11);
                world.playSound(null, pos, SoundEvents.BLOCK_WOOD_HIT, SoundCategory.BLOCKS, 1.0F, 1.2F);
                event.getItemStack().damageItem(1, event.getEntityPlayer());
            }
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onEntityJoinWorld(net.minecraftforge.event.entity.EntityJoinWorldEvent event) {
        if (event.getWorld().isRemote) return;
        if (event.getEntity().getClass() == EntityItem.class) {
            EntityItem old = (EntityItem) event.getEntity();
            if (!old.getItem().isEmpty() && ModItems.isFireproof(old.getItem().getItem())) {
                fr.frostbreker.netherite.entity.EntityFireproofItem fp = new fr.frostbreker.netherite.entity.EntityFireproofItem(
                        event.getWorld(), old.posX, old.posY, old.posZ, old.getItem().copy());
                fp.motionX = old.motionX;
                fp.motionY = old.motionY;
                fp.motionZ = old.motionZ;
                fp.setPickupDelay(10);
                event.setCanceled(true);
                event.getWorld().spawnEntity(fp);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.world.isRemote) return;
        EntityPlayer p = event.player;
        int lvl = EnchantmentHelper.getEnchantmentLevel(EnchantmentSoulSpeed.SOUL_SPEED, p.getItemStackFromSlot(EntityEquipmentSlot.FEET));
        if (lvl > 0) {
            Block under = p.world.getBlockState(new BlockPos(p.posX, p.posY - 0.2, p.posZ)).getBlock();
            if (under == Blocks.SOUL_SAND || under == ModBlocks.SOUL_SOIL) {
                p.addPotionEffect(new PotionEffect(MobEffects.SPEED, 15, lvl - 1, true, false));
            }
        }
    }

    @SubscribeEvent
    public static void onProjectileImpact(net.minecraftforge.event.entity.ProjectileImpactEvent event) {
        if (event.getEntity().world.isRemote) return;
        if (event.getRayTraceResult() != null && event.getRayTraceResult().typeOfHit == net.minecraft.util.math.RayTraceResult.Type.BLOCK) {
            BlockPos pos = event.getRayTraceResult().getBlockPos();
            if (event.getEntity().world.getBlockState(pos).getBlock() == ModBlocks.TARGET) {
                double dx = Math.abs((event.getRayTraceResult().hitVec.x - pos.getX()) - 0.5D);
                double dy = Math.abs((event.getRayTraceResult().hitVec.y - pos.getY()) - 0.5D);
                double dz = Math.abs((event.getRayTraceResult().hitVec.z - pos.getZ()) - 0.5D);
                double dist = Math.max(Math.max(dx, dy), dz);
                int power = Math.max(1, Math.min(15, (int) Math.ceil(15.0D * (0.5D - dist) / 0.5D)));
                ((fr.frostbreker.netherite.block.SpecialBlocks116.Target) ModBlocks.TARGET).trigger(event.getEntity().world, pos, power);
            }
        }
    }

    @SubscribeEvent
    public static void onCompassTooltip(net.minecraftforge.event.entity.player.ItemTooltipEvent event) {
        net.minecraft.item.ItemStack s = event.getItemStack();
        if (s.getItem() == net.minecraft.init.Items.COMPASS && s.hasTagCompound() && s.getTagCompound().hasKey("LodestoneX")) {
            net.minecraft.nbt.NBTTagCompound tag = s.getTagCompound();
            event.getToolTip().add(net.minecraft.util.text.TextFormatting.LIGHT_PURPLE + "Lodestone Compass: "
                    + tag.getInteger("LodestoneX") + ", " + tag.getInteger("LodestoneY") + ", " + tag.getInteger("LodestoneZ"));
        }
    }
}
