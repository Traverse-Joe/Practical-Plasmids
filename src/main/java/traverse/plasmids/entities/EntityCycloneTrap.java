package traverse.plasmids.entities;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import traverse.plasmids.registry.ModEntities;
import traverse.plasmids.util.Utils;

public class EntityCycloneTrap extends ThrowableItemProjectile {

	public EntityCycloneTrap(EntityType<? extends EntityCycloneTrap> type, Level level) {
		super(type, level);
	}

	public EntityCycloneTrap(Level level, LivingEntity thrower) {
		super(ModEntities.CYCLONE_TRAP.get(), thrower, level, new ItemStack(Items.SNOWBALL));
	}

	@Override
	protected Item getDefaultItem() {
		return Items.SNOWBALL;
	}

	@Override
	protected void onHitEntity(EntityHitResult result) {
		super.onHitEntity(result);
		Entity entity = result.getEntity();
		entity.hurt(this.damageSources().thrown(this, this.getOwner()), 0.1F);
		entity.push(0, 2.0D, 0);
	}

	@Override
	protected void onHit(HitResult result) {
		super.onHit(result);
		if (!this.level().isClientSide()) {
			Utils.spawnParticles(this, ParticleTypes.LARGE_SMOKE, 8, this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D, 0.05D);
			this.discard();
		}
	}
}
