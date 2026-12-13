package traverse.plasmids.util;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

public class Utils {

    /**
     * Spawns particles
     */
    public static void spawnParticles(Entity entity, ParticleOptions particleType, int numberOfParticles, double xPos, double yPos, double zPos, double xOffset, double yOffset, double zOffset, double speed) {
        spawnParticles(entity.level(), particleType, numberOfParticles, xPos, yPos, zPos, xOffset, yOffset, zOffset, speed);
    }

    /**
     * Spawns particles
     */
    public static void spawnParticles(Level level, ParticleOptions particleType, int numberOfParticles, double xPos, double yPos, double zPos, double xOffset, double yOffset, double zOffset, double speed) {
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(particleType, xPos, yPos, zPos, numberOfParticles, xOffset, yOffset, zOffset, speed);
        }
        else for (int i = 0; i < numberOfParticles; i++) level.addParticle(particleType, xPos + level.getRandom().nextDouble() * xOffset, yPos + level.getRandom().nextDouble() * yOffset, zPos + level.getRandom().nextDouble() * zOffset, level.getRandom().nextDouble() * speed, level.getRandom().nextDouble() * speed, level.getRandom().nextDouble() * speed);
    }
}
