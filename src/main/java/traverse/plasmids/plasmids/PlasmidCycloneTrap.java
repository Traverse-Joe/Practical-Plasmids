package traverse.plasmids.plasmids;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.entities.EntityCycloneTrap;
import traverse.plasmids.items.base.ItemBasePlasmid;
import traverse.plasmids.registry.ConfigHandler;
import traverse.plasmids.registry.ModAttachments;

public class PlasmidCycloneTrap extends ItemBasePlasmid {

	public PlasmidCycloneTrap(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (hand == InteractionHand.OFF_HAND && player.getMainHandItem().isEmpty()) {
			if (!level.isClientSide()) {
				IEveHolder holder = ModAttachments.getEve(player);
				int cost = ConfigHandler.EVE_USAGE_PER_CYCLONE_TRAP.get();
				if (holder.getStoredPower() >= cost) {
					EntityCycloneTrap cyclone = new EntityCycloneTrap(level, player);
					cyclone.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
					level.addFreshEntity(cyclone);
					holder.takePower(cost, false);
				}
			}
			return InteractionResult.SUCCESS;
		}
		return super.use(level, player, hand);
	}
}
