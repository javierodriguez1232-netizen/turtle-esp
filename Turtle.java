package showcase.turtleesp;

import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import showcase.turtleesp.mixin.LivingEntityAccessor;

public final class Turtle {
    public static final int PURPLE = 0xAA00AA;

    public static boolean has(Entity entity) {
        if (!(entity instanceof Player player) || player.isSpectator()) return false;
        int slowness = MobEffects.SLOWNESS.value().getColor() & 0xFFFFFF;
        int resistance = MobEffects.RESISTANCE.value().getColor() & 0xFFFFFF;
        boolean slow = false;
        boolean resist = false;
        for (ParticleOptions particle : player.getEntityData().get(LivingEntityAccessor.turtleesp$particles())) {
            if (particle instanceof ColorParticleOption c) {
                int rgb = (Math.round(c.getRed() * 255) << 16)
                        | (Math.round(c.getGreen() * 255) << 8)
                        | Math.round(c.getBlue() * 255);
                slow |= rgb == slowness;
                resist |= rgb == resistance;
            }
        }
        return slow && resist;
    }
}
