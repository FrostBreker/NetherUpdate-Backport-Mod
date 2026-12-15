package fr.frostbreker.netherite.entity;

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
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;

public class EntityHoglin extends EntityMob {
    public EntityHoglin(World worldIn) {
        super(worldIn);
        this.setSize(1.3965F, 1.4F);
    }

    @Override
    protected void initEntityAI() {
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIAttackMelee(this, 1.0D, false));
        this.tasks.addTask(5, new EntityAIWanderAvoidWater(this, 0.7D));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(7, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<>(this, EntityPlayer.class, true));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(40.0D);
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.30D);
        this.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(6.0D);
        this.getEntityAttribute(SharedMonsterAttributes.KNOCKBACK_RESISTANCE).setBaseValue(0.6D);
    }

    private int timeOutsideNether;

    /** Vanilla: a hoglin outside the Nether turns into a zoglin after 300 ticks. */
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.world.isRemote || this.isDead || this instanceof EntityZoglin) return;
        if (this.world.provider.getDimension() == -1) {
            this.timeOutsideNether = 0;
            return;
        }
        if (++this.timeOutsideNether > 300) {
            EntityZoglin zoglin = new EntityZoglin(this.world);
            zoglin.copyLocationAndAnglesFrom(this);
            zoglin.setNoAI(this.isAIDisabled());
            if (this.hasCustomName()) zoglin.setCustomNameTag(this.getCustomNameTag());
            zoglin.addPotionEffect(new net.minecraft.potion.PotionEffect(net.minecraft.init.MobEffects.NAUSEA, 200, 0));
            this.world.spawnEntity(zoglin);
            this.setDead();
        }
    }

    @Override
    public void writeEntityToNBT(net.minecraft.nbt.NBTTagCompound tag) {
        super.writeEntityToNBT(tag);
        tag.setInteger("TimeInOverworld", this.timeOutsideNether);
    }

    @Override
    public void readEntityFromNBT(net.minecraft.nbt.NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        this.timeOutsideNether = tag.getInteger("TimeInOverworld");
    }

    @Override
    protected void dropFewItems(boolean wasRecentlyHit, int lootingModifier) {
        this.dropItem(Items.PORKCHOP, 2 + this.rand.nextInt(3 + lootingModifier));
        if (this.rand.nextBoolean()) {
            this.dropItem(Items.LEATHER, 1 + this.rand.nextInt(1 + lootingModifier));
        }
    }

    @Override protected SoundEvent getAmbientSound() { return fr.frostbreker.netherite.init.ModSounds.HOGLIN_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource s) { return fr.frostbreker.netherite.init.ModSounds.HOGLIN_HURT; }
    @Override protected SoundEvent getDeathSound() { return fr.frostbreker.netherite.init.ModSounds.HOGLIN_DEATH; }
}
