package com.crystalforest;

import com.crystalforest.entity.CrystalWisp;
import com.crystalforest.worldgen.CrystalRegion;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;
import terrablender.api.Regions;

@Mod(CrystalForest.MODID)
public final class CrystalForest {
    public static final String MODID = "crystalforest";
    public static final Logger LOGGER = LogUtils.getLogger();

    /** How common our TerraBlender region is. Vanilla's region weight is 10 by default. */
    private static final int REGION_WEIGHT = 3;

    public static final ResourceKey<Biome> CRYSTAL_FOREST = ResourceKey.create(Registries.BIOME, id("crystal_forest"));

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);

    // ---- Plants ----
    // Crystal Bloom: a glowing crystal flower. Suspicious stew made with it gives Night Vision.
    public static final RegistryObject<Block> CRYSTAL_BLOOM = BLOCKS.register("crystal_bloom",
            () -> new FlowerBlock(MobEffects.NIGHT_VISION, 8.0F, plantProperties("crystal_bloom", MapColor.COLOR_PURPLE, 10)));
    // Shimmer Sprout: little glittering sprouts that cover the forest floor. Stew gives Glowing.
    public static final RegistryObject<Block> SHIMMER_SPROUT = BLOCKS.register("shimmer_sprout",
            () -> new FlowerBlock(MobEffects.GLOWING, 8.0F, plantProperties("shimmer_sprout", MapColor.COLOR_LIGHT_BLUE, 5)));

    public static final RegistryObject<Item> CRYSTAL_BLOOM_ITEM = ITEMS.register("crystal_bloom",
            () -> new BlockItem(CRYSTAL_BLOOM.get(), new Item.Properties().setId(ITEMS.key("crystal_bloom"))));
    public static final RegistryObject<Item> SHIMMER_SPROUT_ITEM = ITEMS.register("shimmer_sprout",
            () -> new BlockItem(SHIMMER_SPROUT.get(), new Item.Properties().setId(ITEMS.key("shimmer_sprout"))));

    // ---- Mob ----
    public static final RegistryObject<EntityType<CrystalWisp>> CRYSTAL_WISP = ENTITIES.register("crystal_wisp",
            () -> EntityType.Builder.of(CrystalWisp::new, MobCategory.CREATURE)
                    .sized(0.35F, 0.6F)
                    .clientTrackingRange(8)
                    .build(ENTITIES.key("crystal_wisp")));

    private static BlockBehaviour.Properties plantProperties(String name, MapColor color, int light) {
        return BlockBehaviour.Properties.of()
                .setId(BLOCKS.key(name))
                .mapColor(color)
                .noCollision()
                .instabreak()
                .sound(SoundType.AMETHYST_CLUSTER)
                .offsetType(BlockBehaviour.OffsetType.XZ)
                .pushReaction(PushReaction.DESTROY)
                .lightLevel(state -> light);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    public CrystalForest(FMLJavaModLoadingContext context) {
        var modBusGroup = context.getModBusGroup();
        BLOCKS.register(modBusGroup);
        ITEMS.register(modBusGroup);
        ENTITIES.register(modBusGroup);

        FMLCommonSetupEvent.getBus(modBusGroup).addListener(this::commonSetup);
        BuildCreativeModeTabContentsEvent.BUS.addListener(CrystalForest::addCreative);
        EntityAttributeCreationEvent.BUS.addListener(CrystalForest::registerAttributes);
        SpawnPlacementRegisterEvent.BUS.addListener(CrystalForest::registerSpawnPlacements);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Tell TerraBlender about our region, where the Crystal Forest replaces some forests
        event.enqueueWork(() -> Regions.register(new CrystalRegion(id("overworld"), REGION_WEIGHT)));
    }

    private static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(CRYSTAL_WISP.get(), CrystalWisp.createAttributes().build());
    }

    private static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        event.register(CRYSTAL_WISP.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Mob::checkMobSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(CRYSTAL_BLOOM_ITEM);
            event.accept(SHIMMER_SPROUT_ITEM);
        }
    }
}
