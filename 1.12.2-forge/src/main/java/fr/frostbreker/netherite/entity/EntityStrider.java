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
    private static final net.minecraft.network.datasync.DataParameter<Boolean> SADDLED =
            net.minecraft.network.datasync.EntityDataManager.createKey(EntityStrider.class, net.minecraft.network.datasync.DataSerializers.BOOLEAN);
    private static final java.util.UUID SUFFOCATING_ID = java.util.UUID.fromString("9e362924-01de-4ddd-a2b2-d0f7a405a174");
    private static final net.minecraft.entity.ai.attributes.AttributeModifier SUFFOCATING =
            new net.minecraft.entity.ai.attributes.AttributeModifier(SUFFOCATING_ID, "Strider suffocating modifier", -0.34D, 1).setSaved(false);

    /** Vanilla spawn rule: inside lava, with air right above the lava column. */
    public static final net.minecraft.entity.EntityLiving.SpawnPlacementType IN_LAVA =
            net.minecraftforge.common.util.EnumHelper.addSpawnPlacementType("NETHERITE_IN_LAVA", (world, pos) -> {
                if (world.getBlockState(pos).getMaterial() != net.minecraft.block.material.Material.LAVA) return false;
                net.minecraft.util.math.BlockPos.MutableBlockPos m = new net.minecraft.util.math.BlockPos.MutableBlockPos(pos);
                do {
                    m.move(net.minecraft.util.EnumFacing.UP);
                } while (m.getY() < 255 && world.getBlockState(m).getMaterial() == net.minecraft.block.material.Material.LAVA);
                return world.isAirBlock(m);
            });

    public EntityStrider(World worldIn) {
        super(worldIn);
        this.setSize(0.9F, 1.7F);
        this.isImmuneToFire = true;
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(SADDLED, false);
    }

    public boolean isSaddled() {
        return this.dataManager.get(SADDLED);
    }

    @Override public boolean getCanSpawnHere() { return true; }
    @Override public boolean isNotColliding() { return this.world.checkNoEntityCollision(this.getEntityBoundingBox(), this); }

    @Override
    public void writeEntityToNBT(net.minecraft.nbt.NBTTagCompound tag) {
        super.writeEntityToNBT(tag);
        tag.setBoolean("Saddle", isSaddled());
    }

    @Override
    public void readEntityFromNBT(net.minecraft.nbt.NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        this.dataManager.set(SADDLED, tag.getBoolean("Saddle"));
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
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.175D);
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isInLava()) {
            this.motionY = 0.08D;
            this.onGround = true;
        }
        if (!this.world.isRemote) {
            boolean warm = this.isInLava() || this.world.getBlockState(new net.minecraft.util.math.BlockPos(this.posX, this.posY - 0.1D, this.posZ))
                    .getMaterial() == net.minecraft.block.material.Material.LAVA;
            net.minecraft.entity.ai.attributes.IAttributeInstance speed = this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED);
            if (!warm && speed.getModifier(SUFFOCATING_ID) == null) speed.applyModifier(SUFFOCATING);
            else if (warm && speed.getModifier(SUFFOCATING_ID) != null) speed.removeModifier(SUFFOCATING_ID);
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
        if (held.getItem() == Items.SADDLE && !isSaddled() && !this.isChild()) {
            if (!this.world.isRemote) {
                this.dataManager.set(SADDLED, true);
                this.world.playSound(null, this.posX, this.posY, this.posZ, SoundEvents.ENTITY_PIG_SADDLE, this.getSoundCategory(), 0.5F, 1.0F);
                if (!player.capabilities.isCreativeMode) held.shrink(1);
            }
            return true;
        }
        if (isSaddled() && !this.isBeingRidden() && !player.isSneaking() && !this.isBreedingItem(held)) {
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

    @Override
    protected void dropEquipment(boolean wasRecentlyHit, int lootingModifier) {
        super.dropEquipment(wasRecentlyHit, lootingModifier);
        if (isSaddled()) this.dropItem(Items.SADDLE, 1);
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack.getItem() == Item.getItemFromBlock(ModBlocks.WARPED_FUNGUS);
    }

    @Override public EntityAgeable createChild(EntityAgeable ageable) { return new EntityStrider(this.world); }
    @Override protected SoundEvent getAmbientSound() { return fr.frostbreker.netherite.init.ModSounds.STRIDER_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource s) { return fr.frostbreker.netherite.init.ModSounds.STRIDER_HURT; }
    @Override protected SoundEvent getDeathSound() { return fr.frostbreker.netherite.init.ModSounds.STRIDER_DEATH; }
}
