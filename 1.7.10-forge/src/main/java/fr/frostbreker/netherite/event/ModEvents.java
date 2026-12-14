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
}
