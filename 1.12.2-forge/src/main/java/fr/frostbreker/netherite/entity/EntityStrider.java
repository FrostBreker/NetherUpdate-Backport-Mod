package fr.frostbreker.netherite.entity;

import fr.frostbreker.netherite.init.ModBlocks;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;

public class EntityStrider extends EntityAnimal {
    public EntityStrider(World worldIn) {
        super(worldIn);
        this.setSize(0.9F, 1.7F);
        this.isImmuneToFire = true;
    }

    @Override
    protected void initEntityAI() {
        this.tasks.addTask(1, new EntityAIPanic(this, 1.4D));
        this.tasks.addTask(3, new EntityAITempt(this, 1.1D, Item.getItemFromBlock(ModBlocks.WARPED_FUNGUS), false));
        this.tasks.addTask(5, new EntityAIWander(this, 0.8D));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(7, new EntityAILookIdle(this));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(20.0D);
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.22D);
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isInLava()) {
            this.motionY = 0.08D;
            this.onGround = true;
        }
    }

    @Override
    public boolean processInteract(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.getHeldItem(hand);
        if (this.isBeingRidden() && held.getItem() == fr.frostbreker.netherite.init.ModItems.WARPED_FUNGUS_ON_A_STICK) {
            if (!this.world.isRemote) {
                net.minecraft.util.math.Vec3d look = player.getLookVec();
                this.motionX += look.x * 0.45D;
                this.motionZ += look.z * 0.45D;
                held.damageItem(1, player);
            }
            return true;
        }
        if (held.isEmpty() && !this.isBeingRidden()) {
            if (!this.world.isRemote) player.startRiding(this);
            return true;
        }
        return super.processInteract(player, hand);
    }

    @Override
    public void travel(float strafe, float vertical, float forward) {
        if (this.isBeingRidden() && this.getControllingPassenger() instanceof EntityPlayer) {
            EntityPlayer rider = (EntityPlayer) this.getControllingPassenger();
            boolean holdingStick = rider.getHeldItemMainhand().getItem() == fr.frostbreker.netherite.init.ModItems.WARPED_FUNGUS_ON_A_STICK
                    || rider.getHeldItemOffhand().getItem() == fr.frostbreker.netherite.init.ModItems.WARPED_FUNGUS_ON_A_STICK;
            if (holdingStick) {
                this.rotationYaw = rider.rotationYaw;
                this.prevRotationYaw = this.rotationYaw;
                this.rotationPitch = rider.rotationPitch * 0.5F;
                this.setRotation(this.rotationYaw, this.rotationPitch);
                this.renderYawOffset = this.rotationYaw;
                this.rotationYawHead = this.rotationYaw;
                this.setAIMoveSpeed(0.28F);
                super.travel(0.0F, 0.0F, 1.0F);
                return;
            }
        }
        super.travel(strafe, vertical, forward);
    }

    @Override
    public net.minecraft.entity.Entity getControllingPassenger() {
        return this.getPassengers().isEmpty() ? null : this.getPassengers().get(0);
    }

    @Override
    protected void dropFewItems(boolean wasRecentlyHit, int lootingModifier) {
        this.dropItem(Items.STRING, 2 + this.rand.nextInt(4 + lootingModifier));
    }

    @Override public EntityAgeable createChild(EntityAgeable ageable) { return new EntityStrider(this.world); }
    @Override protected SoundEvent getAmbientSound() { return SoundEvents.ENTITY_CHICKEN_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource s) { return SoundEvents.ENTITY_CHICKEN_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.ENTITY_CHICKEN_DEATH; }
}
