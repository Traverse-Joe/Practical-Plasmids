package traverse.plasmids.entities;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import traverse.plasmids.registry.ModEntities;
import traverse.plasmids.util.Utils;

public class EntityFreeze extends ThrowableItemProjectile {

	public EntityFreeze(EntityType<? extends EntityFreeze> type, Level level) {
		super(type, level);
	}

	public EntityFreeze(Level level, LivingEntity thrower) {
		super(ModEntities.FREEZE.get(), thrower, level, new ItemStack(Items.SNOWBALL));
	}

	@Override
	protected Item getDefaultItem() {
		return Items.SNOWBALL;
	}

	@Override
	protected void onHitEntity(EntityHitResult result) {
		super.onHitEntity(result);
		Entity entity = result.getEntity();
		entity.hurt(this.damageSources().thrown(this, this.getOwner()), 0.5F);
		if (entity instanceof Monster monster) {
			monster.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 260, 30, false, false));
		}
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
