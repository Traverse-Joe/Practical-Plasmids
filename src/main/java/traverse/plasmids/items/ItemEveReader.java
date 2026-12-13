package traverse.plasmids.items;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.registry.ModAttachments;

public class ItemEveReader extends Item {

	public ItemEveReader(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (level instanceof ServerLevel serverLevel) {
			player.hurtServer(serverLevel, player.damageSources().generic(), 0.01F);
			IEveHolder holder = ModAttachments.getEve(player);
			player.sendOverlayMessage(Component.translatable("message.plasmids.eve_reader").append(String.valueOf(holder.getStoredPower())).withStyle(ChatFormatting.BLUE));
		}
		return InteractionResult.SUCCESS;
	}
}
