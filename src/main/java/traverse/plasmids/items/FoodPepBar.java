package traverse.plasmids.items;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import traverse.plasmids.registry.ModAttachments;

public class FoodPepBar extends Item {
	public FoodPepBar(Properties properties) {
		super(properties);
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		if (!level.isClientSide() && entity instanceof Player player) {
			ModAttachments.getEve(player).givePower(1, false);
		}
		return super.finishUsingItem(stack, level, entity);
	}
}
