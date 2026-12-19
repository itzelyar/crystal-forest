package com.crystalforest.worldgen;

import com.crystalforest.CrystalForest;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

/**
 * A TerraBlender region. Inside it the world generates like vanilla,
 * except that forests, birch forests and flower forests become Crystal Forests.
 */
public class CrystalRegion extends Region {
    public CrystalRegion(Identifier name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        this.addModifiedVanillaOverworldBiomes(mapper, builder -> {
            builder.replaceBiome(Biomes.FOREST, CrystalForest.CRYSTAL_FOREST);
            builder.replaceBiome(Biomes.BIRCH_FOREST, CrystalForest.CRYSTAL_FOREST);
            builder.replaceBiome(Biomes.FLOWER_FOREST, CrystalForest.CRYSTAL_FOREST);
        });
    }
}
