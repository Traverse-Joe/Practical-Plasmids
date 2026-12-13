package traverse.plasmids;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import traverse.plasmids.registry.ModEntities;

@Mod(value = Globals.MODID, dist = Dist.CLIENT)
public class PracticalPlasmidsClient {

	public PracticalPlasmidsClient(IEventBus modBus) {
		modBus.addListener(PracticalPlasmidsClient::registerRenderers);
	}

	private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(ModEntities.FREEZE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(ModEntities.CYCLONE_TRAP.get(), ThrownItemRenderer::new);
	}
}
