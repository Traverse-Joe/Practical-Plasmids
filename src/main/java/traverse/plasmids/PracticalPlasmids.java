package traverse.plasmids;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import traverse.plasmids.registry.ConfigHandler;
import traverse.plasmids.registry.MobDrops;
import traverse.plasmids.registry.ModAttachments;
import traverse.plasmids.registry.ModCreativeTabs;
import traverse.plasmids.registry.ModEntities;
import traverse.plasmids.registry.ModItems;

@Mod(Globals.MODID)
public class PracticalPlasmids {

	public PracticalPlasmids(IEventBus modBus, ModContainer container) {
		container.registerConfig(ModConfig.Type.LOCAL, ConfigHandler.SPEC);

		ModItems.ITEMS.register(modBus);
		ModEntities.ENTITY_TYPES.register(modBus);
		ModAttachments.ATTACHMENT_TYPES.register(modBus);
		ModCreativeTabs.CREATIVE_MODE_TABS.register(modBus);

		NeoForge.EVENT_BUS.addListener(MobDrops::onLivingDrops);
	}
}
