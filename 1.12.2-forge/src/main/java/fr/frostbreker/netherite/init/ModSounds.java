package fr.frostbreker.netherite.init;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = NetherUpdateMod.MOD_ID)
public final class ModSounds {
    public static final SoundEvent MUSIC_DISC_PIGSTEP = create("music_disc.pigstep");

    private ModSounds() {}

    private static SoundEvent create(String path) {
        ResourceLocation loc = NetherUpdateMod.id(path);
        return new SoundEvent(loc).setRegistryName(loc);
    }

    @SubscribeEvent
    public static void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().register(MUSIC_DISC_PIGSTEP);
    }
}
