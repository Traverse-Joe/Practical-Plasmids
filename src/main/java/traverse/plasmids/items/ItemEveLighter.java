package traverse.plasmids.items;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.registry.ModAttachments;

public class ItemEveLighter extends Item {
	public ItemEveLighter(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		Player player = context.getPlayer();
		if (!level.isClientSide() && player != null) {
			IEveHolder holder = ModAttachments.getEve(player);
			if (holder.getStoredPower() >= 5) {

				BlockPos pos = context.getClickedPos().relative(context.getClickedFace());

				if (!player.mayUseItemAt(pos, context.getClickedFace(), context.getItemInHand())) {
					return InteractionResult.FAIL;
				}
				else {
					if (level.isEmptyBlock(pos)) {
						level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 0.6F + level.getRandom().nextFloat() * 0.4F, level.getRandom().nextFloat() * 0.4F + 0.8F);
						level.setBlock(pos, Blocks.FIRE.defaultBlockState(), 11);
						holder.takePower(5, false);
					}
				}

			}
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	public @Nullable ItemStackTemplate getCraftingRemainder(ItemInstance instance) {
		int damage = instance.getOrDefault(DataComponents.DAMAGE, 0) + 1;
		if (damage >= instance.getOrDefault(DataComponents.MAX_DAMAGE, 0)) return null;
		return new ItemStackTemplate(this, DataComponentPatch.builder().set(DataComponents.DAMAGE, damage).build());
	}
}
