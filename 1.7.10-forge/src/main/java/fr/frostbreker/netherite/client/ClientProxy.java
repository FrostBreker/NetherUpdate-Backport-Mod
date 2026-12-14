package fr.frostbreker.netherite.client;

import cpw.mods.fml.client.registry.RenderingRegistry;
import fr.frostbreker.netherite.CommonProxy;
import fr.frostbreker.netherite.NetherUpdateMod;
import fr.frostbreker.netherite.entity.Entities116;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;

public class ClientProxy extends CommonProxy {
    private static final ResourceLocation PIGLIN_TEX = new ResourceLocation(NetherUpdateMod.MOD_ID, "textures/entity/piglin.png");
    private static final ResourceLocation PIGLIN_BRUTE_TEX = new ResourceLocation(NetherUpdateMod.MOD_ID, "textures/entity/piglin_brute.png");
    private static final ResourceLocation HOGLIN_TEX = new ResourceLocation(NetherUpdateMod.MOD_ID, "textures/entity/hoglin.png");
    private static final ResourceLocation ZOGLIN_TEX = new ResourceLocation(NetherUpdateMod.MOD_ID, "textures/entity/zoglin.png");
    private static final ResourceLocation STRIDER_TEX = new ResourceLocation(NetherUpdateMod.MOD_ID, "textures/entity/strider.png");

    @Override
    public void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(Entities116.Piglin.class,
                new RenderBiped(new Models116.Piglin(), 0.5F) {
                    @Override protected ResourceLocation getEntityTexture(EntityLiving e) { return PIGLIN_TEX; }
                    @Override protected ResourceLocation getEntityTexture(Entity e) { return PIGLIN_TEX; }
                });
        RenderingRegistry.registerEntityRenderingHandler(Entities116.PiglinBrute.class,
                new RenderBiped(new Models116.Piglin(), 0.5F) {
                    @Override protected ResourceLocation getEntityTexture(EntityLiving e) { return PIGLIN_BRUTE_TEX; }
                    @Override protected ResourceLocation getEntityTexture(Entity e) { return PIGLIN_BRUTE_TEX; }
                });
        RenderingRegistry.registerEntityRenderingHandler(Entities116.Hoglin.class,
                new RenderLiving(new Models116.Hoglin(), 0.8F) {
                    @Override protected ResourceLocation getEntityTexture(Entity e) { return HOGLIN_TEX; }
                });
        RenderingRegistry.registerEntityRenderingHandler(Entities116.Zoglin.class,
                new RenderLiving(new Models116.Hoglin(), 0.8F) {
                    @Override protected ResourceLocation getEntityTexture(Entity e) { return ZOGLIN_TEX; }
                });
        RenderingRegistry.registerEntityRenderingHandler(Entities116.Strider.class,
                new RenderLiving(new Models116.Strider(), 0.5F) {
                    @Override protected ResourceLocation getEntityTexture(Entity e) { return STRIDER_TEX; }
                });
    }
}
