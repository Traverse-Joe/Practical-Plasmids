package traverse.plasmids.registry;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

public class MobDrops {

	public static void onLivingDrops(LivingDropsEvent event) {
		if (event.getEntity() instanceof Monster monster && monster.getRandom().nextInt(5) == 0) {
			event.getDrops().add(new ItemEntity(monster.level(), monster.getX(), monster.getY(), monster.getZ(), new ItemStack(ModItems.EVE_SHARD.get())));
		}
	}
}
