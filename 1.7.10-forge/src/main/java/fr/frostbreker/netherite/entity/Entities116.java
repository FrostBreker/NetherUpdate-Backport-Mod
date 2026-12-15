package fr.frostbreker.netherite.entity;

import fr.frostbreker.netherite.init.ModBlocks;
import fr.frostbreker.netherite.init.ModItems;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public final class Entities116 {
    private Entities116() {}

    public static class Piglin extends EntityMob {
        public Piglin(World world) {
            super(world);
            this.setSize(0.6F, 1.95F);
            this.setCurrentItemOrArmor(0, new ItemStack(Items.golden_sword));
            this.tasks.addTask(0, new EntityAISwimming(this));
            this.tasks.addTask(2, new EntityAIAttackOnCollide(this, EntityPlayer.class, 1.0D, false));
            this.tasks.addTask(5, new EntityAIWander(this, 0.8D));
            this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
            this.tasks.addTask(7, new EntityAILookIdle(this));
            this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
            this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, true));
        }

        @Override protected boolean isAIEnabled() { return true; }

        @Override
        protected void applyEntityAttributes() {
            super.applyEntityAttributes();
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(16.0D);
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.35D);
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(5.0D);
        }

        private int admireTicks;
        private int timeOutsideNether;

        public boolean isAdmiring() { return admireTicks > 0; }

        /** Vanilla: opening a guarded container or mining gold angers piglins that see the player. */
        public void angerAt(EntityPlayer player) {
            if (player.capabilities.isCreativeMode || !this.canEntityBeSeen(player)) return;
            this.setAttackTarget(player);
            this.setRevengeTarget(player);
        }

        private void startAdmiring() {
            this.setCurrentItemOrArmor(0, new ItemStack(Items.gold_ingot));
            this.admireTicks = 120;
            this.getNavigator().clearPathEntity();
            this.playSound("mob.zombiepig.zpig", 1.0F, 1.3F);
        }

        @Override
        public void onLivingUpdate() {
            super.onLivingUpdate();
            if (this.getAttackTarget() instanceof EntityPlayer && isWearingGold((EntityPlayer) this.getAttackTarget())
                    && this.getAITarget() != this.getAttackTarget()) {
                this.setAttackTarget(null);
            }
            if (this.worldObj.isRemote || this.isDead) return;
            if (isAdmiring()) {
                this.getNavigator().clearPathEntity();
                if (--this.admireTicks == 0) {
                    this.setCurrentItemOrArmor(0, new ItemStack(Items.golden_sword));
                    net.minecraft.entity.item.EntityItem drop = this.entityDropItem(PiglinBarter.roll(this.rand), 0.5F);
                    EntityPlayer near = this.worldObj.getClosestPlayerToEntity(this, 8.0D);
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
            if (this.worldObj.provider.dimensionId != -1) {
                if (++this.timeOutsideNether > 300) zombify();
            } else {
                this.timeOutsideNether = 0;
            }
        }

        @SuppressWarnings("unchecked")
        private void pickUpGold() {
            java.util.List<net.minecraft.entity.item.EntityItem> items = this.worldObj.getEntitiesWithinAABB(
                    net.minecraft.entity.item.EntityItem.class, this.boundingBox.expand(8.0D, 4.0D, 8.0D));
            for (net.minecraft.entity.item.EntityItem item : items) {
                ItemStack st = item.getEntityItem();
                if (st == null || st.getItem() != Items.gold_ingot || item.delayBeforeCanPickup > 0) continue;
                if (this.getDistanceSqToEntity(item) < 2.25D) {
                    st.stackSize--;
                    if (st.stackSize <= 0) item.setDead();
                    startAdmiring();
                } else {
                    this.getNavigator().tryMoveToEntityLiving(item, 1.0D);
                }
                return;
            }
        }

        private void zombify() {
            net.minecraft.entity.monster.EntityPigZombie zombie = new net.minecraft.entity.monster.EntityPigZombie(this.worldObj);
            zombie.copyLocationAndAnglesFrom(this);
            zombie.setCurrentItemOrArmor(0, new ItemStack(Items.golden_sword));
            if (this.hasCustomNameTag()) zombie.setCustomNameTag(this.getCustomNameTag());
            zombie.addPotionEffect(new net.minecraft.potion.PotionEffect(net.minecraft.potion.Potion.confusion.id, 200, 0));
            this.worldObj.spawnEntityInWorld(zombie);
            this.setDead();
        }

        @Override
        public void writeEntityToNBT(net.minecraft.nbt.NBTTagCompound tag) {
            super.writeEntityToNBT(tag);
            tag.setInteger("AdmireTicks", this.admireTicks);
            tag.setInteger("TimeInOverworld", this.timeOutsideNether);
        }

        @Override
        public void readEntityFromNBT(net.minecraft.nbt.NBTTagCompound tag) {
            super.readEntityFromNBT(tag);
            this.admireTicks = tag.getInteger("AdmireTicks");
            this.timeOutsideNether = tag.getInteger("TimeInOverworld");
        }

        private static boolean isWearingGold(EntityPlayer p) {
            for (int i = 0; i < 4; i++) {
                ItemStack s = p.inventory.armorInventory[i];
                if (s != null && s.getItem() instanceof ItemArmor
                        && ((ItemArmor) s.getItem()).getArmorMaterial() == ItemArmor.ArmorMaterial.GOLD) {
                    return true;
                }
            }
            return false;
        }

        @Override
        protected boolean interact(EntityPlayer player) {
            ItemStack held = player.getCurrentEquippedItem();
            if (held != null && held.getItem() == Items.gold_ingot && !isAdmiring() && this.getAttackTarget() == null) {
                if (!this.worldObj.isRemote) {
                    if (!player.capabilities.isCreativeMode) held.stackSize--;
                    startAdmiring();
                }
                return true;
            }
            return super.interact(player);
        }

        @Override protected String getLivingSound() { return "netherite:entity.piglin.ambient"; }
        @Override protected String getHurtSound() { return "netherite:entity.piglin.hurt"; }
        @Override protected String getDeathSound() { return "netherite:entity.piglin.death"; }
    }

    public static class PiglinBrute extends EntityMob {
        public PiglinBrute(World world) {
            super(world);
            this.setSize(0.6F, 1.95F);
            this.setCurrentItemOrArmor(0, new ItemStack(Items.golden_axe));
            this.tasks.addTask(0, new EntityAISwimming(this));
            this.tasks.addTask(2, new EntityAIAttackOnCollide(this, EntityPlayer.class, 1.1D, false));
            this.tasks.addTask(5, new EntityAIWander(this, 0.8D));
            this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
            this.tasks.addTask(7, new EntityAILookIdle(this));
            this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
            this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, true));
        }

        @Override protected boolean isAIEnabled() { return true; }

        @Override
        protected void applyEntityAttributes() {
            super.applyEntityAttributes();
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(50.0D);
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.35D);
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(7.0D);
        }

        @Override protected String getLivingSound() { return "netherite:entity.piglin.ambient"; }
        @Override protected String getHurtSound() { return "netherite:entity.piglin.hurt"; }
        @Override protected String getDeathSound() { return "netherite:entity.piglin.death"; }
    }

    public static class Hoglin extends EntityMob {
        public Hoglin(World world) {
            super(world);
            this.setSize(1.3965F, 1.4F);
            this.tasks.addTask(0, new EntityAISwimming(this));
            this.tasks.addTask(2, new EntityAIAttackOnCollide(this, EntityPlayer.class, 1.0D, false));
            this.tasks.addTask(5, new EntityAIWander(this, 0.7D));
            this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
            this.tasks.addTask(7, new EntityAILookIdle(this));
            this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
            this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, true));
        }

        @Override protected boolean isAIEnabled() { return true; }

        @Override
        protected void applyEntityAttributes() {
            super.applyEntityAttributes();
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(40.0D);
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.30D);
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(6.0D);
            this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.6D);
        }

        private int timeOutsideNether;

        /** Vanilla: a hoglin outside the Nether turns into a zoglin after 300 ticks. */
        @Override
        public void onLivingUpdate() {
            super.onLivingUpdate();
            if (this.worldObj.isRemote || this.isDead || this instanceof Zoglin) return;
            if (this.worldObj.provider.dimensionId == -1) {
                this.timeOutsideNether = 0;
                return;
            }
            if (++this.timeOutsideNether > 300) {
                Zoglin zoglin = new Zoglin(this.worldObj);
                zoglin.copyLocationAndAnglesFrom(this);
                if (this.hasCustomNameTag()) zoglin.setCustomNameTag(this.getCustomNameTag());
                zoglin.addPotionEffect(new net.minecraft.potion.PotionEffect(net.minecraft.potion.Potion.confusion.id, 200, 0));
                this.worldObj.spawnEntityInWorld(zoglin);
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
        protected void dropFewItems(boolean hit, int looting) {
            this.dropItem(Items.porkchop, 2 + this.rand.nextInt(3 + looting));
            if (this.rand.nextBoolean()) this.dropItem(Items.leather, 1 + this.rand.nextInt(1 + looting));
        }

        @Override protected String getLivingSound() { return "netherite:entity.hoglin.ambient"; }
        @Override protected String getHurtSound() { return "netherite:entity.hoglin.hurt"; }
        @Override protected String getDeathSound() { return "netherite:entity.hoglin.death"; }
    }

    public static class Zoglin extends Hoglin {
        public Zoglin(World world) {
            super(world);
            this.isImmuneToFire = true;
        }

        @Override public EnumCreatureAttribute getCreatureAttribute() { return EnumCreatureAttribute.UNDEAD; }

        @Override
        protected void applyEntityAttributes() {
            super.applyEntityAttributes();
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(40.0D);
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(6.0D);
        }

        @Override
        protected void dropFewItems(boolean hit, int looting) {
            this.dropItem(Items.rotten_flesh, 1 + this.rand.nextInt(3 + looting));
        }
    }

    public static class Strider extends EntityAnimal {
        public Strider(World world) {
            super(world);
            this.setSize(0.9F, 1.7F);
            this.isImmuneToFire = true;
            this.tasks.addTask(1, new EntityAIPanic(this, 1.4D));
            this.tasks.addTask(3, new EntityAITempt(this, 1.1D, Item.getItemFromBlock(ModBlocks.WARPED_FUNGUS), false));
            this.tasks.addTask(5, new EntityAIWander(this, 0.8D));
            this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
            this.tasks.addTask(7, new EntityAILookIdle(this));
        }

        @Override protected boolean isAIEnabled() { return true; }

        @Override
        protected void applyEntityAttributes() {
            super.applyEntityAttributes();
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(20.0D);
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.175D);
        }

        private static final java.util.UUID SUFFOCATING_ID = java.util.UUID.fromString("9e362924-01de-4ddd-a2b2-d0f7a405a174");
        private static final net.minecraft.entity.ai.attributes.AttributeModifier SUFFOCATING =
                new net.minecraft.entity.ai.attributes.AttributeModifier(SUFFOCATING_ID, "Strider suffocating modifier", -0.34D, 1).setSaved(false);

        @Override
        protected void entityInit() {
            super.entityInit();
            this.dataWatcher.addObject(16, Byte.valueOf((byte) 0));
        }

        public boolean isSaddled() { return this.dataWatcher.getWatchableObjectByte(16) == 1; }
        private void setSaddled(boolean b) { this.dataWatcher.updateObject(16, Byte.valueOf((byte) (b ? 1 : 0))); }

        @Override public boolean getCanSpawnHere() { return true; }

        @Override
        public void writeEntityToNBT(net.minecraft.nbt.NBTTagCompound tag) {
            super.writeEntityToNBT(tag);
            tag.setBoolean("Saddle", isSaddled());
        }

        @Override
        public void readEntityFromNBT(net.minecraft.nbt.NBTTagCompound tag) {
            super.readEntityFromNBT(tag);
            setSaddled(tag.getBoolean("Saddle"));
        }

        @Override
        public boolean isBreedingItem(ItemStack stack) {
            return stack != null && stack.getItem() == Item.getItemFromBlock(ModBlocks.WARPED_FUNGUS);
        }

        @Override
        protected void dropEquipment(boolean hit, int looting) {
            super.dropEquipment(hit, looting);
            if (isSaddled()) this.dropItem(Items.saddle, 1);
        }

        @Override
        public void onLivingUpdate() {
            super.onLivingUpdate();
            if (this.handleLavaMovement()) {
                this.motionY = 0.08D;
                this.onGround = true;
            }
            if (!this.worldObj.isRemote) {
                boolean warm = this.handleLavaMovement() || this.worldObj.getBlock((int) Math.floor(this.posX),
                        (int) Math.floor(this.posY - 0.1D), (int) Math.floor(this.posZ)).getMaterial() == net.minecraft.block.material.Material.lava;
                net.minecraft.entity.ai.attributes.IAttributeInstance speed = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
                if (!warm && speed.getModifier(SUFFOCATING_ID) == null) speed.applyModifier(SUFFOCATING);
                else if (warm && speed.getModifier(SUFFOCATING_ID) != null) speed.removeModifier(SUFFOCATING);
            }
        }

        @Override
        public boolean interact(EntityPlayer player) {
            ItemStack held = player.getCurrentEquippedItem();
            if (this.riddenByEntity == player && held != null && held.getItem() == ModItems.WARPED_FUNGUS_ON_A_STICK) {
                if (!this.worldObj.isRemote) {
                    Vec3 look = player.getLookVec();
                    this.motionX += look.xCoord * 0.45D;
                    this.motionZ += look.zCoord * 0.45D;
                    held.damageItem(1, player);
                }
                return true;
            }
            if (held != null && held.getItem() == Items.saddle && !isSaddled() && !this.isChild()) {
                if (!this.worldObj.isRemote) {
                    setSaddled(true);
                    this.worldObj.playSoundAtEntity(this, "mob.horse.leather", 0.5F, 1.0F);
                    if (!player.capabilities.isCreativeMode) held.stackSize--;
                }
                return true;
            }
            if (isSaddled() && this.riddenByEntity == null && !player.isSneaking() && !isBreedingItem(held)) {
                if (!this.worldObj.isRemote) player.mountEntity(this);
                return true;
            }
            return super.interact(player);
        }

        @Override
        public void moveEntityWithHeading(float strafe, float forward) {
            if (this.riddenByEntity instanceof EntityPlayer) {
                EntityPlayer rider = (EntityPlayer) this.riddenByEntity;
                ItemStack held = rider.getCurrentEquippedItem();
                if (held != null && held.getItem() == ModItems.WARPED_FUNGUS_ON_A_STICK) {
                    this.prevRotationYaw = this.rotationYaw = rider.rotationYaw;
                    this.rotationPitch = rider.rotationPitch * 0.5F;
                    this.setRotation(this.rotationYaw, this.rotationPitch);
                    this.rotationYawHead = this.renderYawOffset = this.rotationYaw;
                    this.setAIMoveSpeed(0.28F);
                    super.moveEntityWithHeading(0.0F, 1.0F);
                    return;
                }
            }
            super.moveEntityWithHeading(strafe, forward);
        }

        @Override
        protected void dropFewItems(boolean hit, int looting) {
            this.dropItem(Items.string, 2 + this.rand.nextInt(4 + looting));
        }

        @Override public EntityAgeable createChild(EntityAgeable ageable) { return new Strider(this.worldObj); }
        @Override protected String getLivingSound() { return "netherite:entity.strider.ambient"; }
        @Override protected String getHurtSound() { return "netherite:entity.strider.hurt"; }
        @Override protected String getDeathSound() { return "netherite:entity.strider.death"; }
    }
}
