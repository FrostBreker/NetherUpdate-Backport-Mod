package fr.frostbreker.netherite.init;

import fr.frostbreker.netherite.NetherUpdateMod;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = NetherUpdateMod.MOD_ID)
public final class ModSounds {
    private static final List<SoundEvent> ALL = new ArrayList<>();

    public static final SoundEvent MUSIC_DISC_PIGSTEP = create("music_disc.pigstep");
    public static final SoundEvent PIGLIN_AMBIENT = create("entity.piglin.ambient");
    public static final SoundEvent PIGLIN_ANGRY = create("entity.piglin.angry");
    public static final SoundEvent PIGLIN_HURT = create("entity.piglin.hurt");
    public static final SoundEvent PIGLIN_DEATH = create("entity.piglin.death");
    public static final SoundEvent PIGLIN_ADMIRING_ITEM = create("entity.piglin.admiring_item");
    public static final SoundEvent PIGLIN_CONVERTED = create("entity.piglin.converted_to_zombified");
    public static final SoundEvent PIGLIN_BRUTE_AMBIENT = create("entity.piglin_brute.ambient");
    public static final SoundEvent PIGLIN_BRUTE_HURT = create("entity.piglin_brute.hurt");
    public static final SoundEvent PIGLIN_BRUTE_DEATH = create("entity.piglin_brute.death");
    public static final SoundEvent HOGLIN_AMBIENT = create("entity.hoglin.ambient");
    public static final SoundEvent HOGLIN_ANGRY = create("entity.hoglin.angry");
    public static final SoundEvent HOGLIN_ATTACK = create("entity.hoglin.attack");
    public static final SoundEvent HOGLIN_HURT = create("entity.hoglin.hurt");
    public static final SoundEvent HOGLIN_DEATH = create("entity.hoglin.death");
    public static final SoundEvent HOGLIN_CONVERTED = create("entity.hoglin.converted_to_zombified");
    public static final SoundEvent ZOGLIN_AMBIENT = create("entity.zoglin.ambient");
    public static final SoundEvent ZOGLIN_HURT = create("entity.zoglin.hurt");
    public static final SoundEvent ZOGLIN_DEATH = create("entity.zoglin.death");
    public static final SoundEvent STRIDER_AMBIENT = create("entity.strider.ambient");
    public static final SoundEvent STRIDER_HURT = create("entity.strider.hurt");
    public static final SoundEvent STRIDER_DEATH = create("entity.strider.death");
    public static final SoundEvent STRIDER_HAPPY = create("entity.strider.happy");

    private ModSounds() {}

    private static SoundEvent create(String path) {
        ResourceLocation loc = NetherUpdateMod.id(path);
        SoundEvent se = new SoundEvent(loc).setRegistryName(loc);
        ALL.add(se);
        return se;
    }

    @SubscribeEvent
    public static void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll(ALL.toArray(new SoundEvent[0]));
    }
}
