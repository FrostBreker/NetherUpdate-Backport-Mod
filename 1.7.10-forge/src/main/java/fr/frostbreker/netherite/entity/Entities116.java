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
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.32D);
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(5.0D);
        }

        @Override
        public void onLivingUpdate() {
            super.onLivingUpdate();
            if (this.getAttackTarget() instanceof EntityPlayer && isWearingGold((EntityPlayer) this.getAttackTarget())) {
                this.setAttackTarget(null);
            }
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
            if (held != null && held.getItem() == Items.gold_ingot) {
                if (!this.worldObj.isRemote) {
                    if (!player.capabilities.isCreativeMode) held.stackSize--;
                    this.entityDropItem(rollBarterLoot(), 0.5F);
                }
                return true;
            }
            return super.interact(player);
        }

        private ItemStack rollBarterLoot() {
            switch (this.rand.nextInt(9)) {
                case 0: return new ItemStack(Items.ender_pearl, 2 + this.rand.nextInt(3));
                case 1: return new ItemStack(ModBlocks.CRYING_OBSIDIAN, 1 + this.rand.nextInt(3));
                case 2: return new ItemStack(ModBlocks.BLACKSTONE, 8 + this.rand.nextInt(9));
                case 3: return new ItemStack(Blocks.soul_sand, 2 + this.rand.nextInt(7));
                case 4: return new ItemStack(Items.fire_charge, 1 + this.rand.nextInt(2));
                case 5: return new ItemStack(Items.quartz, 5 + this.rand.nextInt(8));
                case 6: return new ItemStack(Items.leather, 2 + this.rand.nextInt(3));
                case 7: return new ItemStack(Blocks.obsidian, 1);
                default: return new ItemStack(Blocks.gravel, 8 + this.rand.nextInt(9));
            }
        }

        @Override protected String getLivingSound() { return "mob.zombiepig.zpig"; }
        @Override protected String getHurtSound() { return "mob.zombiepig.zpighurt"; }
        @Override protected String getDeathSound() { return "mob.zombiepig.zpigdeath"; }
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
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(9.0D);
        }

        @Override protected String getLivingSound() { return "mob.zombiepig.zpig"; }
        @Override protected String getHurtSound() { return "mob.zombiepig.zpighurt"; }
        @Override protected String getDeathSound() { return "mob.zombiepig.zpigdeath"; }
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

        @Override
        protected void dropFewItems(boolean hit, int looting) {
            this.dropItem(Items.porkchop, 2 + this.rand.nextInt(3 + looting));
            if (this.rand.nextBoolean()) this.dropItem(Items.leather, 1 + this.rand.nextInt(1 + looting));
        }

        @Override protected String getLivingSound() { return "mob.pig.say"; }
        @Override protected String getHurtSound() { return "mob.pig.say"; }
        @Override protected String getDeathSound() { return "mob.pig.death"; }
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
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(7.0D);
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
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.22D);
        }

        @Override
        public void onLivingUpdate() {
            super.onLivingUpdate();
            if (this.handleLavaMovement()) {
                this.motionY = 0.08D;
                this.onGround = true;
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
            if (this.riddenByEntity == null && held == null) {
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
        @Override protected String getLivingSound() { return "mob.chicken.say"; }
        @Override protected String getHurtSound() { return "mob.chicken.hurt"; }
        @Override protected String getDeathSound() { return "mob.chicken.hurt"; }
    }
}
