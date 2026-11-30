package insane96mcp.explosiontweaks.feature;

import insane96mcp.explosiontweaks.ExplosionTweaks;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * CLIENT config, as particles are spawned by the client when it receives the explosion from the server
 */
@LoadFeature(module = ExplosionTweaks.CLIENT_MODULE, name = "Particles", canBeDisabled = false)
public class ExplosionParticles extends Feature {
	@Config(description = "Somewhere around 1.15 Mojang (for performance issues) removed the poof particles from Explosions. If enabled, explosions that break blocks show a cloud of poof and smoke particles instead of the big explosion particle. Disable them if you have a low end PC.\nThese particles aren't shown when explosion power is < 2")
	public static Boolean poofParticles = true;
	@Config(description = "Removes the vanilla particles spawned by explosions (the ones not replaced by poof particles).")
	public static Boolean disableExplosionParticles = true;

	/**
	 * Called client side in place of the vanilla explosion particle.
	 * @return true if the vanilla particle must not be spawned
	 */
	public static boolean onExplosionParticles(Level level, Explosion explosion) {
		if (!Feature.isEnabled(ExplosionParticles.class))
			return false;

		if (poofParticles
				&& explosion.radius() >= 2
				&& explosion.interactsWithBlocks()
				&& !explosion.getToBlow().isEmpty()) {
			spawnPoofParticles(level, explosion.center(), explosion.radius());
			return true;
		}
		return disableExplosionParticles;
	}

	private static void spawnPoofParticles(Level level, Vec3 center, float radius) {
		int particleCount = (int) (radius * 100);
		for (int i = 0; i < particleCount; i++) {
			spawnParticle(level, center, radius, 0.4f, true);
			spawnParticle(level, center, radius * 1.25f, 0.7f, false);
		}
	}

	private static void spawnParticle(Level level, Vec3 center, float size, float speed, boolean poof) {
		double halfSize = size / 2f;
		double x = center.x + level.random.nextFloat() * size - halfSize;
		double y = center.y + level.random.nextFloat() * size - halfSize;
		double z = center.z + level.random.nextFloat() * size - halfSize;
		Vec3 dir = new Vec3(x - center.x, y - center.y, z - center.z).normalize().scale(speed);
		level.addParticle(poof ? ParticleTypes.POOF : ParticleTypes.SMOKE, x, y, z, dir.x, dir.y, dir.z);
	}
}
