package fr.frostbreker.netherite.client;

import fr.frostbreker.netherite.NetherUpdateMod;
import fr.frostbreker.netherite.entity.EntityHoglin;
import fr.frostbreker.netherite.entity.EntityPiglin;
import fr.frostbreker.netherite.entity.EntityPiglinBrute;
import fr.frostbreker.netherite.entity.EntityStrider;
import fr.frostbreker.netherite.entity.EntityZoglin;
import fr.frostbreker.netherite.init.ModBlocks;
import fr.frostbreker.netherite.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = NetherUpdateMod.MOD_ID, value = Side.CLIENT)
public final class ClientSetup {
    private static final ResourceLocation PIGLIN_TEX = NetherUpdateMod.id("textures/entity/piglin.png");
    private static final ResourceLocation PIGLIN_BRUTE_TEX = NetherUpdateMod.id("textures/entity/piglin_brute.png");
    private static final ResourceLocation HOGLIN_TEX = NetherUpdateMod.id("textures/entity/hoglin.png");
    private static final ResourceLocation ZOGLIN_TEX = NetherUpdateMod.id("textures/entity/zoglin.png");
    private static final ResourceLocation STRIDER_TEX = NetherUpdateMod.id("textures/entity/strider.png");

    private ClientSetup() {}

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        for (Block b : ModBlocks.ALL_BLOCKS) {
            ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(b), 0,
                    new ModelResourceLocation(b.getRegistryName(), "inventory"));
        }
        for (Item i : ModItems.ALL_ITEMS) {
            ModelLoader.setCustomModelResourceLocation(i, 0,
                    new ModelResourceLocation(i.getRegistryName(), "inventory"));
        }
        RenderingRegistry.registerEntityRenderingHandler(EntityPiglin.class,
                m -> new RenderBiped<EntityPiglin>(m, new Models116.Piglin(), 0.5F) {
                    @Override protected ResourceLocation getEntityTexture(EntityPiglin e) { return PIGLIN_TEX; }
                });
        RenderingRegistry.registerEntityRenderingHandler(EntityHoglin.class,
                m -> new RenderLiving<EntityHoglin>(m, new Models116.Hoglin(), 0.8F) {
                    @Override protected ResourceLocation getEntityTexture(EntityHoglin e) { return HOGLIN_TEX; }
                });
        RenderingRegistry.registerEntityRenderingHandler(EntityStrider.class,
                m -> new RenderLiving<EntityStrider>(m, new Models116.Strider(), 0.5F) {
                    @Override protected ResourceLocation getEntityTexture(EntityStrider e) { return STRIDER_TEX; }
                });
        RenderingRegistry.registerEntityRenderingHandler(EntityPiglinBrute.class,
                m -> new RenderBiped<EntityPiglinBrute>(m, new Models116.Piglin(), 0.5F) {
                    @Override protected ResourceLocation getEntityTexture(EntityPiglinBrute e) { return PIGLIN_BRUTE_TEX; }
                });
        RenderingRegistry.registerEntityRenderingHandler(EntityZoglin.class,
                m -> new RenderLiving<EntityZoglin>(m, new Models116.Hoglin(), 0.8F) {
                    @Override protected ResourceLocation getEntityTexture(EntityZoglin e) { return ZOGLIN_TEX; }
                });
    }
}
