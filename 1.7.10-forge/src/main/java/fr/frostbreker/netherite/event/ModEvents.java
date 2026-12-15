package fr.frostbreker.netherite.event;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import fr.frostbreker.netherite.entity.EntityFireproofItem;
import fr.frostbreker.netherite.init.ModBlocks;
import fr.frostbreker.netherite.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

public class ModEvents {
    @SubscribeEvent
    public void onAxeStrip(PlayerInteractEvent event) {
        if (event.action != PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK || event.world.isRemote) return;
        ItemStack held = event.entityPlayer.getCurrentEquippedItem();
        if (held == null || !(held.getItem() instanceof ItemAxe)) return;

        Block b = event.world.getBlock(event.x, event.y, event.z);
        Block stripped = null;
        if (b == ModBlocks.CRIMSON_STEM) stripped = ModBlocks.STRIPPED_CRIMSON_STEM;
        else if (b == ModBlocks.CRIMSON_HYPHAE) stripped = ModBlocks.STRIPPED_CRIMSON_HYPHAE;
        else if (b == ModBlocks.WARPED_STEM) stripped = ModBlocks.STRIPPED_WARPED_STEM;
        else if (b == ModBlocks.WARPED_HYPHAE) stripped = ModBlocks.STRIPPED_WARPED_HYPHAE;

        if (stripped != null) {
            int meta = event.world.getBlockMetadata(event.x, event.y, event.z);
            event.world.setBlock(event.x, event.y, event.z, stripped, meta, 3);
            held.damageItem(1, event.entityPlayer);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onEntityJoinWorld(EntityJoinWorldEvent event) {
        if (event.world.isRemote) return;
        if (event.entity.getClass() == EntityItem.class) {
            EntityItem old = (EntityItem) event.entity;
            ItemStack stack = old.getEntityItem();
            if (stack != null && stack.getItem() != null && ModItems.isFireproof(stack.getItem())) {
                EntityFireproofItem fp = new EntityFireproofItem(event.world, old.posX, old.posY, old.posZ, stack.copy());
                fp.motionX = old.motionX;
                fp.motionY = old.motionY;
                fp.motionZ = old.motionZ;
                fp.delayBeforeCanPickup = 10;
                event.setCanceled(true);
                event.world.spawnEntityInWorld(fp);
            }
        }
    }

    @SubscribeEvent
    public void onPlayerTick(cpw.mods.fml.common.gameevent.TickEvent.PlayerTickEvent event) {
        if (event.phase != cpw.mods.fml.common.gameevent.TickEvent.Phase.END || event.player.worldObj.isRemote) return;
        net.minecraft.entity.player.EntityPlayer p = event.player;
        ItemStack boots = p.inventory.armorInventory[0];
        int lvl = net.minecraft.enchantment.EnchantmentHelper.getEnchantmentLevel(
                fr.frostbreker.netherite.enchantment.EnchantmentSoulSpeed.SOUL_SPEED.effectId, boots);
        if (lvl > 0) {
            Block under = p.worldObj.getBlock((int) Math.floor(p.posX), (int) Math.floor(p.posY - 0.2), (int) Math.floor(p.posZ));
            if (under == net.minecraft.init.Blocks.soul_sand || under == ModBlocks.SOUL_SOIL) {
                p.addPotionEffect(new net.minecraft.potion.PotionEffect(net.minecraft.potion.Potion.moveSpeed.id, 15, lvl - 1, true));
            }
        }
    }

    /** 1.16 biome rules on 1.7.10's single Nether biome. */
    @SubscribeEvent
    public void onCheckSpawn(net.minecraftforge.event.entity.living.LivingSpawnEvent.CheckSpawn event) {
        if (event.world.provider.dimensionId != -1) return;
        boolean hoglin = event.entityLiving.getClass() == fr.frostbreker.netherite.entity.Entities116.Hoglin.class;
        boolean piglin = event.entityLiving.getClass() == fr.frostbreker.netherite.entity.Entities116.Piglin.class;
        if (!hoglin && !piglin) return;
        int region = fr.frostbreker.netherite.worldgen.NetherUpdateWorldGen.getNetherRegion(
                event.world.getSeed(), (int) Math.floor(event.x), (int) Math.floor(event.z));
        boolean ok = region == fr.frostbreker.netherite.worldgen.NetherUpdateWorldGen.REGION_CRIMSON
                || (piglin && region == fr.frostbreker.netherite.worldgen.NetherUpdateWorldGen.REGION_WASTES);
        if (!ok) event.setResult(cpw.mods.fml.common.eventhandler.Event.Result.DENY);
    }

    /**
     * Strider spawning on the lava surface (vanilla: in lava with air above the lava column, weight 60, groups of 1-2).
     * 1.7.10 has no lava spawn placement, so a small spawner runs every 100 ticks near each Nether player.
     */
    @SubscribeEvent
    public void onWorldTick(cpw.mods.fml.common.gameevent.TickEvent.WorldTickEvent event) {
        net.minecraft.world.World w = event.world;
        if (event.phase != cpw.mods.fml.common.gameevent.TickEvent.Phase.END || w.isRemote
                || w.provider.dimensionId != -1 || w.getTotalWorldTime() % 100 != 0) return;
        for (Object o : w.playerEntities) {
            net.minecraft.entity.player.EntityPlayer p = (net.minecraft.entity.player.EntityPlayer) o;
            if (w.getEntitiesWithinAABB(fr.frostbreker.netherite.entity.Entities116.Strider.class,
                    p.boundingBox.expand(64.0D, 64.0D, 64.0D)).size() >= 4) continue;
            double angle = w.rand.nextDouble() * Math.PI * 2.0D;
            double dist = 24.0D + w.rand.nextDouble() * 40.0D;
            int x = (int) Math.floor(p.posX + Math.cos(angle) * dist);
            int z = (int) Math.floor(p.posZ + Math.sin(angle) * dist);
            if (!w.blockExists(x, 64, z)) continue;
            for (int y = 120; y > 8; y--) {
                if (w.getBlock(x, y, z).getMaterial() == net.minecraft.block.material.Material.lava && w.isAirBlock(x, y + 1, z)) {
                    int count = 1 + w.rand.nextInt(2);
                    for (int i = 0; i < count; i++) {
                        fr.frostbreker.netherite.entity.Entities116.Strider s = new fr.frostbreker.netherite.entity.Entities116.Strider(w);
                        s.setLocationAndAngles(x + 0.5D, y + 0.5D, z + 0.5D, w.rand.nextFloat() * 360.0F, 0.0F);
                        cpw.mods.fml.common.eventhandler.Event.Result r = net.minecraftforge.event.ForgeEventFactory.canEntitySpawn(
                                s, w, (float) s.posX, (float) s.posY, (float) s.posZ);
                        if (r == cpw.mods.fml.common.eventhandler.Event.Result.DENY) break;
                        w.spawnEntityInWorld(s);
                    }
                    break;
                }
                if (!w.isAirBlock(x, y, z)) break;
            }
        }
    }

    private static boolean isGuardedByPiglins(Block b) {
        return b == net.minecraft.init.Blocks.chest || b == net.minecraft.init.Blocks.trapped_chest || b == net.minecraft.init.Blocks.ender_chest
                || b == net.minecraft.init.Blocks.gold_block || b == net.minecraft.init.Blocks.gold_ore
                || b == ModBlocks.NETHER_GOLD_ORE || b == ModBlocks.GILDED_BLACKSTONE;
    }

    @SuppressWarnings("unchecked")
    private static void angerNearbyPiglins(net.minecraft.entity.player.EntityPlayer player, int x, int y, int z) {
        if (player == null || player.worldObj.isRemote || player.capabilities.isCreativeMode) return;
        java.util.List<fr.frostbreker.netherite.entity.Entities116.Piglin> list = player.worldObj.getEntitiesWithinAABB(
                fr.frostbreker.netherite.entity.Entities116.Piglin.class,
                net.minecraft.util.AxisAlignedBB.getBoundingBox(x - 16, y - 16, z - 16, x + 17, y + 17, z + 17));
        for (fr.frostbreker.netherite.entity.Entities116.Piglin p : list) p.angerAt(player);
    }

    @SubscribeEvent
    public void onOpenGuarded(PlayerInteractEvent event) {
        if (event.action != PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK || event.world.isRemote || event.entityPlayer.isSneaking()) return;
        Block b = event.world.getBlock(event.x, event.y, event.z);
        if (b != net.minecraft.init.Blocks.gold_block && b != net.minecraft.init.Blocks.gold_ore && isGuardedByPiglins(b)) {
            angerNearbyPiglins(event.entityPlayer, event.x, event.y, event.z);
        }
    }

    @SubscribeEvent
    public void onBreakGuarded(net.minecraftforge.event.world.BlockEvent.BreakEvent event) {
        if (isGuardedByPiglins(event.block)) angerNearbyPiglins(event.getPlayer(), event.x, event.y, event.z);
    }
}
