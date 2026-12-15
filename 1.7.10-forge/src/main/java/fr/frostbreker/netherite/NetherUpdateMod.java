package fr.frostbreker.netherite;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import fr.frostbreker.frostbackport.api.BackportCapabilities;
import fr.frostbreker.netherite.entity.Entities116;
import fr.frostbreker.netherite.entity.EntityFireproofItem;
import fr.frostbreker.netherite.event.ModEvents;
import fr.frostbreker.netherite.init.ModBlocks;
import fr.frostbreker.netherite.init.ModItems;
import fr.frostbreker.netherite.init.ModRecipes;
import fr.frostbreker.netherite.worldgen.NetherUpdateWorldGen;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.item.Item;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.oredict.OreDictionary;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = NetherUpdateMod.MOD_ID, name = "NetherUpdate", version = "2.0.1-1.7.10",
        acceptedMinecraftVersions = "[1.7.10]", dependencies = "required-after:frostbackport@[1.0.1,)")
public class NetherUpdateMod {
    public static final String MOD_ID = "netherite";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    @Mod.Instance(MOD_ID)
    public static NetherUpdateMod instance;

    @SidedProxy(clientSide = "fr.frostbreker.netherite.client.ClientProxy",
            serverSide = "fr.frostbreker.netherite.CommonProxy")
    public static CommonProxy proxy;

    public static final CreativeTabs TAB = new CreativeTabs("netherite") {
        @Override
        public Item getTabIconItem() {
            return ModItems.NETHERITE_INGOT;
        }
    };

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ModBlocks.registerAll();
        ModItems.registerAll();

        EntityRegistry.registerModEntity(EntityFireproofItem.class, "fireproof_item", 0, this, 64, 20, true);
        registerMob(Entities116.Piglin.class, "piglin", 1, 0x995F40, 0xF9F3A4);
        registerMob(Entities116.PiglinBrute.class, "piglin_brute", 2, 0x592A10, 0xF9F3A4);
        registerMob(Entities116.Hoglin.class, "hoglin", 3, 0xC66E55, 0x5F6464);
        registerMob(Entities116.Zoglin.class, "zoglin", 4, 0xC66E55, 0xE6E6E6);
        registerMob(Entities116.Strider.class, "strider", 5, 0x9C3436, 0x4D494D);

        BackportCapabilities.registerFeature("netherite:netherite_gear");
        BackportCapabilities.registerFeature("netherite:crimson_warped_wood");
        BackportCapabilities.registerFeature("netherite:blackstone_basalt");
        BackportCapabilities.registerFeature("netherite:soul_blocks");
        BackportCapabilities.registerFeature("netherite:respawn_anchor");
        BackportCapabilities.registerFeature("netherite:nether_mobs");
        // Disabled nether_mobs stops natural spawns of these mobs (handled by FrostBackportLib)
        BackportCapabilities.bindEntity("netherite:nether_mobs", Entities116.Piglin.class);
        BackportCapabilities.bindEntity("netherite:nether_mobs", Entities116.PiglinBrute.class);
        BackportCapabilities.bindEntity("netherite:nether_mobs", Entities116.Hoglin.class);
        BackportCapabilities.bindEntity("netherite:nether_mobs", Entities116.Zoglin.class);
        BackportCapabilities.bindEntity("netherite:nether_mobs", Entities116.Strider.class);
    }

    private void registerMob(Class<? extends Entity> cls, String name, int modId, int bgColor, int fgColor) {
        int globalId = EntityRegistry.findGlobalUniqueEntityId();
        EntityRegistry.registerGlobalEntityID(cls, name, globalId, bgColor, fgColor);
        EntityRegistry.registerModEntity(cls, name, modId, this, 64, 3, true);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.registerRenderers();
        ModRecipes.registerAll();
        GameRegistry.registerWorldGenerator(new NetherUpdateWorldGen(), 5);

        ModEvents events = new ModEvents();
        MinecraftForge.EVENT_BUS.register(events);
        FMLCommonHandler.instance().bus().register(events);

        // 1.7.10 has one Nether biome: ModEvents keeps piglins in the nether wastes / crimson regions and
        // hoglins in the crimson region. Striders spawn on lava through ModEvents.onWorldTick.
        EntityRegistry.addSpawn(Entities116.Piglin.class, 15, 3, 4, EnumCreatureType.monster, BiomeGenBase.hell);
        EntityRegistry.addSpawn(Entities116.Hoglin.class, 9, 3, 4, EnumCreatureType.monster, BiomeGenBase.hell);

        OreDictionary.registerOre("ingotNetherite", ModItems.NETHERITE_INGOT);
        OreDictionary.registerOre("scrapNetherite", ModItems.NETHERITE_SCRAP);
        OreDictionary.registerOre("blockNetherite", ModBlocks.NETHERITE_BLOCK);
        OreDictionary.registerOre("oreAncientDebris", ModBlocks.ANCIENT_DEBRIS);
        OreDictionary.registerOre("plankWood", ModBlocks.CRIMSON_PLANKS);
        OreDictionary.registerOre("plankWood", ModBlocks.WARPED_PLANKS);
        OreDictionary.registerOre("logWood", ModBlocks.CRIMSON_STEM);
        OreDictionary.registerOre("logWood", ModBlocks.STRIPPED_CRIMSON_STEM);
        OreDictionary.registerOre("logWood", ModBlocks.WARPED_STEM);
        OreDictionary.registerOre("logWood", ModBlocks.STRIPPED_WARPED_STEM);
        OreDictionary.registerOre("cobblestone", ModBlocks.BLACKSTONE);

        LOGGER.info("NetherUpdate 2.0.1-1.7.10 initialized with FrostBackportLib!");
    }
}
