package traverse.plasmids.plasmids;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.items.base.ItemBasePlasmid;
import traverse.plasmids.registry.ConfigHandler;
import traverse.plasmids.registry.ModAttachments;

public class PlasmidOrionSun extends ItemBasePlasmid {
	public PlasmidOrionSun(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Player player = context.getPlayer();
		Level level = context.getLevel();
		if (player != null && context.getHand() == InteractionHand.OFF_HAND && player.getMainHandItem().isEmpty()) {
			if (!level.isClientSide()) {
				IEveHolder holder = ModAttachments.getEve(player);
				int cost = ConfigHandler.EVE_USAGE_PER_ORION_SUN.get();
				if (holder.getStoredPower() >= cost) {
					BlockHitResult hit = new BlockHitResult(context.getClickLocation(), context.getClickedFace(), context.getClickedPos(), context.isInside());
					UseOnContext torchContext = new UseOnContext(level, player, context.getHand(), new ItemStack(Items.TORCH), hit);
					if (Items.TORCH.useOn(torchContext).consumesAction()) {
						holder.takePower(cost, false);
					}
				}
			}
			return InteractionResult.SUCCESS;
		}
		return super.useOn(context);
	}
}
