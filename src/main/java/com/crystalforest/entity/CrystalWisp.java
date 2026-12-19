package com.crystalforest.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Crystal Wisp: a small glowing spirit that lives in the Crystal Forest.
 * It flies around trailing sparkles. Feed it an amethyst shard and it gives you
 * a gift back (once a minute). It also behaves like an allay: give it another
 * item and it collects more of that item for you.
 */
public class CrystalWisp extends Allay {
    /** Ticks until the wisp will give another gift (1200 ticks = 1 minute). */
    private static final int GIFT_COOLDOWN = 1200;
    private int giftCooldown;

    public CrystalWisp(EntityType<? extends Allay> type, Level level) {
        super(type, level);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!held.is(Items.AMETHYST_SHARD)) {
            return super.mobInteract(player, hand); // normal allay behaviour
        }
        if (this.level() instanceof ServerLevel server) {
            if (giftCooldown > 0) {
                // Not hungry yet
                server.sendParticles(ParticleTypes.SMOKE, getX(), getY() + 0.4, getZ(), 4, 0.15, 0.15, 0.15, 0.01);
                return InteractionResult.SUCCESS;
            }
            held.consume(1, player);
            giftCooldown = GIFT_COOLDOWN;
            this.spawnAtLocation(server, WispGifts.roll(this.getRandom()));
            this.playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.0F, 1.5F);
            server.sendParticles(ParticleTypes.HAPPY_VILLAGER, getX(), getY() + 0.4, getZ(), 8, 0.3, 0.3, 0.3, 0.0);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (giftCooldown > 0) {
            giftCooldown--;
        }
        // Sparkle trail (client side only)
        if (this.level().isClientSide() && this.getRandom().nextInt(5) == 0) {
            this.level().addParticle(ParticleTypes.END_ROD,
                    this.getRandomX(0.4), this.getRandomY(), this.getRandomZ(0.4),
                    0.0, -0.02, 0.0);
        }
    }
}
