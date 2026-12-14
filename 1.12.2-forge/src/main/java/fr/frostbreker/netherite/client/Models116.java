package fr.frostbreker.netherite.client;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public final class Models116 {
    private Models116() {}

    public static class Piglin extends ModelBiped {
        private final ModelRenderer leftEar;
        private final ModelRenderer rightEar;

        public Piglin() {
            super(0.0F, 0.0F, 64, 64);
            this.bipedHead = new ModelRenderer(this, 0, 0);
            this.bipedHead.addBox(-5.0F, -8.0F, -4.0F, 10, 8, 8);
            this.bipedHead.setTextureOffset(31, 1).addBox(-2.0F, -4.0F, -5.0F, 4, 4, 1);
            this.bipedHead.setTextureOffset(2, 4).addBox(2.0F, -2.0F, -5.0F, 1, 2, 1);
            this.bipedHead.setTextureOffset(2, 0).addBox(-3.0F, -2.0F, -5.0F, 1, 2, 1);
            this.bipedHead.setRotationPoint(0.0F, 0.0F, 0.0F);

            this.leftEar = new ModelRenderer(this, 51, 6);
            this.leftEar.addBox(0.0F, 0.0F, -2.0F, 1, 5, 4);
            this.leftEar.setRotationPoint(4.5F, -6.0F, 0.0F);
            this.leftEar.rotateAngleZ = -0.5236F;
            this.bipedHead.addChild(leftEar);

            this.rightEar = new ModelRenderer(this, 39, 6);
            this.rightEar.addBox(-1.0F, 0.0F, -2.0F, 1, 5, 4);
            this.rightEar.setRotationPoint(-4.5F, -6.0F, 0.0F);
            this.rightEar.rotateAngleZ = 0.5236F;
            this.bipedHead.addChild(rightEar);
        }
    }

    public static class Hoglin extends ModelBase {
        private final ModelRenderer body, head, legFL, legFR, legBL, legBR;

        public Hoglin() {
            this.textureWidth = 128;
            this.textureHeight = 64;
            this.body = new ModelRenderer(this, 1, 1);
            this.body.addBox(-8.0F, -7.0F, -13.0F, 16, 14, 26);
            this.body.setRotationPoint(0.0F, 7.0F, 0.0F);

            this.head = new ModelRenderer(this, 61, 1);
            this.head.addBox(-7.0F, -3.0F, -19.0F, 14, 6, 19);
            this.head.setRotationPoint(0.0F, 2.0F, -12.0F);
            this.head.rotateAngleX = 0.7854F;

            this.legFR = new ModelRenderer(this, 66, 42);
            this.legFR.addBox(-3.0F, 0.0F, -3.0F, 6, 14, 6);
            this.legFR.setRotationPoint(-4.0F, 10.0F, -8.5F);

            this.legFL = new ModelRenderer(this, 41, 42);
            this.legFL.addBox(-3.0F, 0.0F, -3.0F, 6, 14, 6);
            this.legFL.setRotationPoint(4.0F, 10.0F, -8.5F);

            this.legBR = new ModelRenderer(this, 21, 45);
            this.legBR.addBox(-2.5F, 0.0F, -2.5F, 5, 11, 5);
            this.legBR.setRotationPoint(-5.0F, 13.0F, 10.0F);

            this.legBL = new ModelRenderer(this, 0, 45);
            this.legBL.addBox(-2.5F, 0.0F, -2.5F, 5, 11, 5);
            this.legBL.setRotationPoint(5.0F, 13.0F, 10.0F);
        }

        @Override
        public void render(Entity e, float f, float f1, float f2, float f3, float f4, float scale) {
            setRotationAngles(f, f1, f2, f3, f4, scale, e);
            body.render(scale); head.render(scale);
            legFL.render(scale); legFR.render(scale); legBL.render(scale); legBR.render(scale);
        }

        @Override
        public void setRotationAngles(float limbSwing, float limbSwingAmount, float age, float headYaw, float headPitch, float scale, Entity e) {
            float swing = MathHelper.cos(limbSwing * 0.6662F) * 1.1F * limbSwingAmount;
            legFL.rotateAngleX = swing; legBR.rotateAngleX = swing;
            legFR.rotateAngleX = -swing; legBL.rotateAngleX = -swing;
        }
    }

    public static class Strider extends ModelBase {
        private final ModelRenderer body, leftLeg, rightLeg;

        public Strider() {
            this.textureWidth = 64;
            this.textureHeight = 128;
            this.body = new ModelRenderer(this, 0, 0);
            this.body.addBox(-8.0F, -6.0F, -8.0F, 16, 14, 16);
            this.body.setRotationPoint(0.0F, 1.0F, 0.0F);

            this.rightLeg = new ModelRenderer(this, 0, 32);
            this.rightLeg.addBox(-2.0F, 0.0F, -2.0F, 4, 17, 4);
            this.rightLeg.setRotationPoint(-4.0F, 7.0F, 0.0F);

            this.leftLeg = new ModelRenderer(this, 0, 55);
            this.leftLeg.addBox(-2.0F, 0.0F, -2.0F, 4, 17, 4);
            this.leftLeg.setRotationPoint(4.0F, 7.0F, 0.0F);
        }

        @Override
        public void render(Entity e, float f, float f1, float f2, float f3, float f4, float scale) {
            setRotationAngles(f, f1, f2, f3, f4, scale, e);
            body.render(scale); leftLeg.render(scale); rightLeg.render(scale);
        }

        @Override
        public void setRotationAngles(float limbSwing, float limbSwingAmount, float age, float headYaw, float headPitch, float scale, Entity e) {
            float swing = MathHelper.cos(limbSwing * 0.6662F) * 1.0F * limbSwingAmount;
            leftLeg.rotateAngleX = swing;
            rightLeg.rotateAngleX = -swing;
        }
    }
}
