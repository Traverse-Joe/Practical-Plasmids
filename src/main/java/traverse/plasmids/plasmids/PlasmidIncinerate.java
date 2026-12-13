package traverse.plasmids.plasmids;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.items.base.ItemBasePlasmid;
import traverse.plasmids.registry.ConfigHandler;
import traverse.plasmids.registry.ModAttachments;

public class PlasmidIncinerate extends ItemBasePlasmid {

	public PlasmidIncinerate(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
		if (hand == InteractionHand.OFF_HAND && player.getMainHandItem().isEmpty()) {
			if (player.level() instanceof ServerLevel serverLevel) {
				IEveHolder holder = ModAttachments.getEve(player);
				int cost = ConfigHandler.EVE_USAGE_PER_INCINERATE.get();
				if (holder.getStoredPower() >= cost) {
					target.igniteForSeconds(10);
					target.hurtServer(serverLevel, player.damageSources().onFire(), 2.0F);
					serverLevel.playSound(null, player.blockPosition(), SoundEvents.FLINTANDSTEEL_USE, SoundSource.PLAYERS, 2.0F + serverLevel.getRandom().nextFloat() * 3.0F, serverLevel.getRandom().nextFloat() * 0.4F + 0.8F);
					holder.takePower(cost, false);
				}
			}
			return InteractionResult.SUCCESS;
		}
		return super.interactLivingEntity(stack, player, target, hand);
	}
}
