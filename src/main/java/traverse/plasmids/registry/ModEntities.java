package traverse.plasmids.registry;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import traverse.plasmids.Globals;
import traverse.plasmids.entities.EntityCycloneTrap;
import traverse.plasmids.entities.EntityFreeze;

public class ModEntities {

	public static final DeferredRegister.Entities ENTITY_TYPES = DeferredRegister.createEntities(Globals.MODID);

	public static final DeferredHolder<EntityType<?>, EntityType<EntityFreeze>> FREEZE = ENTITY_TYPES.registerEntityType("freeze",
			EntityFreeze::new, MobCategory.MISC, builder -> builder.noLootTable().sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10));

	public static final DeferredHolder<EntityType<?>, EntityType<EntityCycloneTrap>> CYCLONE_TRAP = ENTITY_TYPES.registerEntityType("cyclone_trap",
			EntityCycloneTrap::new, MobCategory.MISC, builder -> builder.noLootTable().sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10));
}
