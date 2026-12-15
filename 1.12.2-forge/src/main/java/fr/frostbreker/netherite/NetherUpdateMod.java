package fr.frostbreker.netherite;

import fr.frostbreker.frostbackport.api.BackportCapabilities;
import fr.frostbreker.netherite.entity.EntityHoglin;
import fr.frostbreker.netherite.entity.EntityPiglin;
import fr.frostbreker.netherite.entity.EntityStrider;
import fr.frostbreker.netherite.init.ModBlocks;
import fr.frostbreker.netherite.init.ModItems;
import fr.frostbreker.netherite.worldgen.NetherUpdateWorldGen;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Biomes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = NetherUpdateMod.MOD_ID, name = "NetherUpdate", version = "2.0.1-1.12.2",
        acceptedMinecraftVersions = "[1.12.2]", dependencies = "required-after:frostbackport@[1.0.1,)")
public class NetherUpdateMod {
    public static final String MOD_ID = "netherite";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    @Mod.Instance(MOD_ID)
    public static NetherUpdateMod instance;

    public static final CreativeTabs TAB = new CreativeTabs("netherite") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.NETHERITE_INGOT);
        }
    };

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        BackportCapabilities.registerFeature("netherite:netherite_gear");
        BackportCapabilities.registerFeature("netherite:crimson_warped_wood");
        BackportCapabilities.registerFeature("netherite:blackstone_basalt");
        BackportCapabilities.registerFeature("netherite:soul_blocks");
        BackportCapabilities.registerFeature("netherite:respawn_anchor");
        BackportCapabilities.registerFeature("netherite:nether_mobs");
        // Disabled nether_mobs stops natural spawns of these mobs (handled by FrostBackportLib)
        for (String mob : new String[]{"piglin", "piglin_brute", "hoglin", "zoglin", "strider"}) {
            BackportCapabilities.bindEntity("netherite:nether_mobs", id(mob));
        }
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        GameRegistry.registerWorldGenerator(new NetherUpdateWorldGen(), 5);

        // Smelting recipes
        if (BackportCapabilities.isFeatureEnabled("netherite:netherite_gear")) {
            GameRegistry.addSmelting(ModBlocks.ANCIENT_DEBRIS, new ItemStack(ModItems.NETHERITE_SCRAP), 2.0F);
        }
        GameRegistry.addSmelting(ModBlocks.NETHER_GOLD_ORE, new ItemStack(net.minecraft.init.Items.GOLD_INGOT), 1.0F);
        if (BackportCapabilities.isFeatureEnabled("netherite:blackstone_basalt")) {
            GameRegistry.addSmelting(ModBlocks.POLISHED_BLACKSTONE_BRICKS, new ItemStack(ModBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS), 0.1F);
        }
        GameRegistry.addSmelting(net.minecraft.init.Blocks.NETHER_BRICK, new ItemStack(ModBlocks.CRACKED_NETHER_BRICKS), 0.1F);

        // OreDictionary for FrostBackportLib & 3rd-party mod synergies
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

        // Nether spawns. 1.12 has one Nether biome, so ModEvents limits piglins to the nether wastes and
        // crimson forest regions and hoglins to the crimson forest region, like the 1.16 biomes.
        EntityRegistry.addSpawn(EntityPiglin.class, 15, 3, 4, EnumCreatureType.MONSTER, Biomes.HELL);
        EntityRegistry.addSpawn(EntityHoglin.class, 9, 3, 4, EnumCreatureType.MONSTER, Biomes.HELL);
        EntityRegistry.addSpawn(EntityStrider.class, 60, 1, 2, EnumCreatureType.CREATURE, Biomes.HELL);
        net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(EntityStrider.class, EntityStrider.IN_LAVA);

        LOGGER.info("NetherUpdate 2.0.1-1.12.2 initialized with FrostBackportLib!");
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
