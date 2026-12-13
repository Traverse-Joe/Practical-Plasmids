package traverse.plasmids.plasmids;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.phys.Vec3;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.items.base.ItemBasePlasmid;
import traverse.plasmids.registry.ConfigHandler;
import traverse.plasmids.registry.ModAttachments;

public class PlasmidSonicBoom extends ItemBasePlasmid {

	public PlasmidSonicBoom(Properties properties) {
		super(properties);
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack stack) {
		return ItemUseAnimation.BOW;
	}

	@Override
	public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
		if (hand == InteractionHand.OFF_HAND && player.getMainHandItem().isEmpty()) {
			if (!player.level().isClientSide()) {
				IEveHolder holder = ModAttachments.getEve(player);
				int cost = ConfigHandler.EVE_USAGE_PER_SONIC_BOOM.get();
				if (holder.getStoredPower() >= cost) {
					holder.takePower(cost, false);
					double multiplier = 2;
					multiplier *= player.getSpeed() * 10;
					Vec3 lookVec = player.getLookAngle().scale(multiplier);
					double yToAdd = lookVec.y;
					if (yToAdd < 0) {
						yToAdd = -yToAdd / 2d;
					}
					target.push(lookVec.x, yToAdd + 0.5, lookVec.z * 4);
				}
			}
			return InteractionResult.SUCCESS;
		}
		return super.interactLivingEntity(stack, player, target, hand);
	}

}
