package fr.frostbreker.netherite.entity;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class EntityFireproofItem extends EntityItem {
    public EntityFireproofItem(World worldIn) {
        super(worldIn);
        this.isImmuneToFire = true;
    }

    public EntityFireproofItem(World worldIn, double x, double y, double z, ItemStack stack) {
        super(worldIn, x, y, z, stack);
        this.isImmuneToFire = true;
    }

    @Override
    public boolean attackEntityFrom(DamageSource source, float amount) {
        if (source.isFireDamage() || source == DamageSource.lava || source == DamageSource.inFire || source == DamageSource.onFire) {
            return false;
        }
        return super.attackEntityFrom(source, amount);
    }

    @Override
    public void onUpdate() {
        this.isImmuneToFire = true;
        super.onUpdate();
        if (this.isBurning()) this.extinguish();
        if (this.handleLavaMovement()) {
            this.motionY = 0.08D;
            this.motionX *= 0.85D;
            this.motionZ *= 0.85D;
        }
    }
}
