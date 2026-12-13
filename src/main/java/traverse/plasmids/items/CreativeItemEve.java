package traverse.plasmids.items;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.registry.ModAttachments;

public class CreativeItemEve extends Item {
	public CreativeItemEve(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (level instanceof ServerLevel serverLevel) {
			IEveHolder holder = ModAttachments.getEve(player);
			holder.givePower(holder.getCapacity() - holder.getStoredPower(), false);
			player.hurtServer(serverLevel, player.damageSources().generic(), 0.1F);
			ItemStack stack = player.getItemInHand(hand);
			if (!player.isCreative()) stack.shrink(1);
		}
		return InteractionResult.SUCCESS;
	}
}
