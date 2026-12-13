package traverse.plasmids.items;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.registry.ModAttachments;

public class ItemEveTrashCan extends Item {
	public ItemEveTrashCan(Properties properties) {
		super(properties);
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack stack) {
		return ItemUseAnimation.BOW;
	}

	@Override
	public int getUseDuration(ItemStack stack, LivingEntity user) {
		return 60;
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		player.startUsingItem(hand);
		return InteractionResult.CONSUME;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		if (level instanceof ServerLevel serverLevel && entity instanceof Player player) {
			IEveHolder holder = ModAttachments.getEve(player);
			holder.takePower(holder.getStoredPower(), false);
			player.hurtServer(serverLevel, player.damageSources().generic(), 0.1F);
		}
		return stack;
	}
}
