package traverse.plasmids.items;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class ItemMedKit extends Item {
	public ItemMedKit(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (!level.isClientSide()) {
			player.addEffect(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 3, false, false));
			player.getItemInHand(hand).hurtAndBreak(1, player, hand);
		}
		return InteractionResult.SUCCESS;
	}
}
