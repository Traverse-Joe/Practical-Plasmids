package traverse.plasmids.plasmids;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.entities.EntityFreeze;
import traverse.plasmids.items.base.ItemBasePlasmid;
import traverse.plasmids.registry.ConfigHandler;
import traverse.plasmids.registry.ModAttachments;

public class PlasmidFreeze extends ItemBasePlasmid {
	public PlasmidFreeze(Properties properties) {
		super(properties);
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack stack) {
		return ItemUseAnimation.BOW;
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (hand == InteractionHand.OFF_HAND && player.getMainHandItem().isEmpty()) {
			player.startUsingItem(hand);
			return InteractionResult.CONSUME;
		}
		return InteractionResult.PASS;
	}

	@Override
	public int getUseDuration(ItemStack stack, LivingEntity user) {
		return 30;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		if (!level.isClientSide() && entity instanceof Player player) {
			IEveHolder holder = ModAttachments.getEve(player);
			int cost = ConfigHandler.EVE_USAGE_PER_FREEZE.get();
			if (holder.getStoredPower() >= cost) {
				EntityFreeze freeze = new EntityFreeze(level, player);
				freeze.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
				level.addFreshEntity(freeze);
				holder.takePower(cost, false);
			}
		}
		return stack;
	}
}
