package fr.frostbreker.netherite.entity;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;

import java.util.List;

/**
 * Piglin with the vanilla 1.16 bartering flow: a gold ingot (given or picked up) is admired for
 * 6 seconds (120 ticks) and then traded against one roll of the piglin_bartering table.
 * Outside the Nether it turns into a zombified piglin after 15 seconds (300 ticks).
 */
public class EntityPiglin extends EntityMob {
    private static final int ADMIRE_TICKS = 120;
    private static final int CONVERSION_TICKS = 300;
    private int admireTicks;
    private int timeOutsideNether;

    public EntityPiglin(World worldIn) {
        super(worldIn);
        this.setSize(0.6F, 1.95F);
        this.setItemStackToSlot(EntityEquipmentSlot.MAINHAND, new ItemStack(Items.GOLDEN_SWORD));
    }

    @Override
    protected void initEntityAI() {
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIAttackMelee(this, 1.0D, false));
        this.tasks.addTask(5, new EntityAIWanderAvoidWater(this, 0.6D));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(7, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<EntityPlayer>(this, EntityPlayer.class, 10, true, false,
                p -> p != null && !isWearingGold(p)));
    }

    public static boolean isWearingGold(EntityPlayer player) {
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
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.35D);
        this.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(5.0D);
    }

    public boolean isAdmiring() {
        return this.admireTicks > 0;
    }

    /** Called when a player angers nearby piglins (opening a guarded container, mining gold). */
    public void angerAt(EntityPlayer player) {
        if (player.capabilities.isCreativeMode || !this.canEntityBeSeen(player)) return;
        this.setAttackTarget(player);
        this.setRevengeTarget(player);
    }

    private void startAdmiring() {
        this.setItemStackToSlot(EntityEquipmentSlot.OFFHAND, new ItemStack(Items.GOLD_INGOT));
        this.setDropChance(EntityEquipmentSlot.OFFHAND, 2.0F);
        this.admireTicks = ADMIRE_TICKS;
        this.getNavigator().clearPath();
        this.playSound(fr.frostbreker.netherite.init.ModSounds.PIGLIN_AMBIENT, 1.0F, 1.3F);
    }

    @Override
    protected boolean processInteract(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.getHeldItem(hand);
        if (held.getItem() == Items.GOLD_INGOT && !isAdmiring() && this.getAttackTarget() == null) {
            if (!this.world.isRemote) {
                if (!player.capabilities.isCreativeMode) held.shrink(1);
                startAdmiring();
            }
            return true;
        }
        return super.processInteract(player, hand);
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.world.isRemote || this.isDead) return;

        if (isAdmiring()) {
            this.getNavigator().clearPath();
            if (--this.admireTicks == 0) {
                this.setItemStackToSlot(EntityEquipmentSlot.OFFHAND, ItemStack.EMPTY);
                EntityItem drop = this.entityDropItem(PiglinBarter.roll(this.rand), 0.5F);
                EntityPlayer near = this.world.getClosestPlayerToEntity(this, 8.0D);
                if (drop != null && near != null) {
                    double dx = near.posX - this.posX, dz = near.posZ - this.posZ;
                    double len = Math.max(0.01D, Math.sqrt(dx * dx + dz * dz));
                    drop.motionX = dx / len * 0.3D;
                    drop.motionZ = dz / len * 0.3D;
                    drop.motionY = 0.25D;
                }
            }
        } else if (this.getAttackTarget() == null && this.ticksExisted % 10 == 0) {
            pickUpGold();
        }

        if (this.world.provider.getDimension() != -1) {
            if (++this.timeOutsideNether > CONVERSION_TICKS) zombify();
        } else {
            this.timeOutsideNether = 0;
        }
    }

    private void pickUpGold() {
        AxisAlignedBB area = this.getEntityBoundingBox().grow(8.0D, 4.0D, 8.0D);
        List<EntityItem> items = this.world.getEntitiesWithinAABB(EntityItem.class, area,
                e -> e != null && !e.cannotPickup() && e.getItem().getItem() == Items.GOLD_INGOT);
        if (items.isEmpty()) return;
        EntityItem target = items.get(0);
        if (this.getDistanceSq(target) < 2.25D) {
            target.getItem().shrink(1);
            if (target.getItem().isEmpty()) target.setDead();
            startAdmiring();
        } else {
            this.getNavigator().tryMoveToEntityLiving(target, 1.0D);
        }
    }

    private void zombify() {
        EntityPigZombie zombie = new EntityPigZombie(this.world);
        zombie.copyLocationAndAnglesFrom(this);
        zombie.setItemStackToSlot(EntityEquipmentSlot.MAINHAND, this.getItemStackFromSlot(EntityEquipmentSlot.MAINHAND).copy());
        zombie.setNoAI(this.isAIDisabled());
        if (this.hasCustomName()) zombie.setCustomNameTag(this.getCustomNameTag());
        zombie.addPotionEffect(new PotionEffect(MobEffects.NAUSEA, 200, 0));
        this.world.spawnEntity(zombie);
        this.setDead();
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound tag) {
        super.writeEntityToNBT(tag);
        tag.setInteger("AdmireTicks", this.admireTicks);
        tag.setInteger("TimeInOverworld", this.timeOutsideNether);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        this.admireTicks = tag.getInteger("AdmireTicks");
        this.timeOutsideNether = tag.getInteger("TimeInOverworld");
    }

    @Override protected SoundEvent getAmbientSound() { return fr.frostbreker.netherite.init.ModSounds.PIGLIN_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource s) { return fr.frostbreker.netherite.init.ModSounds.PIGLIN_HURT; }
    @Override protected SoundEvent getDeathSound() { return fr.frostbreker.netherite.init.ModSounds.PIGLIN_DEATH; }
}
