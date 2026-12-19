package com.crystalforest.entity;

import com.crystalforest.CrystalForest;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** What a Crystal Wisp can give you when you feed it an amethyst shard. */
final class WispGifts {
    private WispGifts() {}

    static ItemStack roll(RandomSource random) {
        int r = random.nextInt(100);
        if (r < 28) return new ItemStack(Items.AMETHYST_SHARD, 2);             // 28%
        if (r < 52) return new ItemStack(Items.GLOWSTONE_DUST, 2 + random.nextInt(3)); // 24%
        if (r < 67) return new ItemStack(CrystalForest.CRYSTAL_BLOOM_ITEM.get()); // 15%
        if (r < 80) return new ItemStack(Items.GLOW_BERRIES, 3);               // 13%
        if (r < 91) return new ItemStack(Items.LAPIS_LAZULI, 3);               // 11%
        if (r < 97) return new ItemStack(Items.EMERALD);                       // 6%
        if (r < 99) return new ItemStack(Items.ECHO_SHARD);                    // 2%
        return new ItemStack(Items.DIAMOND);                                   // 1%
    }
}
