package fr.frostbreker.netherite.entity;

import fr.frostbreker.netherite.init.ModBlocks;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;

public class EntityPiglin extends EntityMob {
    public EntityPiglin(World worldIn) {
        super(worldIn);
        this.setSize(0.6F, 1.95F);
        this.setItemStackToSlot(EntityEquipmentSlot.MAINHAND, new ItemStack(Items.GOLDEN_SWORD));
    }

    @Override
    protected void initEntityAI() {
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIAttackMelee(this, 1.0D, false));
        this.tasks.addTask(5, new EntityAIWanderAvoidWater(this, 0.8D));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(7, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<EntityPlayer>(this, EntityPlayer.class, 10, true, false,
                p -> p != null && !isWearingGold(p)));
    }

    private static boolean isWearingGold(EntityPlayer player) {
        for (ItemStack armor : player.getArmorInventoryList()) {
            if (armor.getItem() instanceof ItemArmor
                    && ((ItemArmor) armor.getItem()).getArmorMaterial() == ItemArmor.ArmorMaterial.GOLD) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(16.0D);
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.32D);
        this.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(5.0D);
    }

    @Override
    protected boolean processInteract(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.getHeldItem(hand);
        if (held.getItem() == Items.GOLD_INGOT) {
            if (!this.world.isRemote) {
                if (!player.capabilities.isCreativeMode) held.shrink(1);
                ItemStack reward = rollBarterLoot();
                this.entityDropItem(reward, 0.5F);
                this.playSound(SoundEvents.ENTITY_ZOMBIE_PIG_AMBIENT, 1.0F, 1.3F);
            }
            return true;
        }
        return super.processInteract(player, hand);
    }

    private ItemStack rollBarterLoot() {
        int r = this.rand.nextInt(9);
        switch (r) {
            case 0: return new ItemStack(Items.ENDER_PEARL, 2 + this.rand.nextInt(3));
            case 1: return new ItemStack(ModBlocks.CRYING_OBSIDIAN, 1 + this.rand.nextInt(3));
            case 2: return new ItemStack(ModBlocks.BLACKSTONE, 8 + this.rand.nextInt(9));
            case 3: return new ItemStack(Blocks.SOUL_SAND, 2 + this.rand.nextInt(7));
            case 4: return new ItemStack(Items.FIRE_CHARGE, 1 + this.rand.nextInt(2));
            case 5: return new ItemStack(Items.QUARTZ, 5 + this.rand.nextInt(8));
            case 6: return new ItemStack(Items.LEATHER, 2 + this.rand.nextInt(3));
            case 7: return new ItemStack(Blocks.OBSIDIAN, 1);
            default: return new ItemStack(Blocks.GRAVEL, 8 + this.rand.nextInt(9));
        }
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.ENTITY_ZOMBIE_PIG_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource s) { return SoundEvents.ENTITY_ZOMBIE_PIG_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.ENTITY_ZOMBIE_PIG_DEATH; }
}
