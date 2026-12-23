package com.mdevlearning.potion.effects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

// Custom TaterEffect
public class TaterEffect extends MobEffect {
    protected TaterEffect() {
        // StatusEffectCategory: Describes if the effect is helpful (BENEFICIAL) or harmful (HARMFUL)
        // colour: int in RGB
        super(MobEffectCategory.BENEFICIAL, 0xC0FF00);
    }

    // Called every tick to check if the effect can be applied or not
    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        // Returning true makes it so the effect is applied every tick
        return true;
    }

    // Called when the effect is applied
    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        // If the entity the effect is applied to is a player
        if (entity instanceof Player) {
            ((Player) entity).giveExperiencePoints(1 << amplifier);
        }

        return super.applyEffectTick(level, entity, amplifier);
    }

}
