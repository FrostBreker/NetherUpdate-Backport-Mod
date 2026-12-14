package fr.frostbreker.netherite.init;

import fr.frostbreker.netherite.NetherUpdateMod;
import fr.frostbreker.netherite.entity.EntityHoglin;
import fr.frostbreker.netherite.entity.EntityPiglin;
import fr.frostbreker.netherite.entity.EntityPiglinBrute;
import fr.frostbreker.netherite.entity.EntityStrider;
import fr.frostbreker.netherite.entity.EntityZoglin;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;

@Mod.EventBusSubscriber(modid = NetherUpdateMod.MOD_ID)
public final class ModEntities {
    private ModEntities() {}

    @SubscribeEvent
    public static void registerEntities(RegistryEvent.Register<EntityEntry> event) {
        event.getRegistry().registerAll(
                EntityEntryBuilder.create().entity(EntityPiglin.class).id(NetherUpdateMod.id("piglin"), 0)
                        .name("piglin").tracker(64, 3, true).egg(0x995F40, 0xF9F3A4).build(),
                EntityEntryBuilder.create().entity(EntityHoglin.class).id(NetherUpdateMod.id("hoglin"), 1)
                        .name("hoglin").tracker(64, 3, true).egg(0xC66E55, 0x5F6464).build(),
                EntityEntryBuilder.create().entity(EntityStrider.class).id(NetherUpdateMod.id("strider"), 2)
                        .name("strider").tracker(64, 3, true).egg(0x9C3436, 0x4D494D).build(),
                EntityEntryBuilder.create().entity(EntityPiglinBrute.class).id(NetherUpdateMod.id("piglin_brute"), 3)
                        .name("piglin_brute").tracker(64, 3, true).egg(0x592A10, 0xF9F3A4).build(),
                EntityEntryBuilder.create().entity(EntityZoglin.class).id(NetherUpdateMod.id("zoglin"), 4)
                        .name("zoglin").tracker(64, 3, true).egg(0xC66E55, 0xE6E6E6).build(),
                EntityEntryBuilder.create().entity(fr.frostbreker.netherite.entity.EntityFireproofItem.class)
                        .id(NetherUpdateMod.id("fireproof_item"), 5).name("fireproof_item").tracker(64, 20, true).build()
        );
    }
}
