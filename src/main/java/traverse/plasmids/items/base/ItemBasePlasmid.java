package traverse.plasmids.items.base;

import org.jspecify.annotations.Nullable;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStackTemplate;
import traverse.plasmids.api.IPlasmid;

public class ItemBasePlasmid extends Item implements IPlasmid {
	public ItemBasePlasmid(Properties properties) {
		super(properties);
	}

	@Override
	public @Nullable ItemStackTemplate getCraftingRemainder(ItemInstance instance) {
		return new ItemStackTemplate(this);
	}
}
