package traverse.plasmids.registry;

import java.util.function.Supplier;

import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import traverse.plasmids.Globals;
import traverse.plasmids.api.IEveHolder;
import traverse.plasmids.energy.implementation.EveContainer;

public class ModAttachments {

	public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Globals.MODID);

	public static final Supplier<AttachmentType<EveContainer>> EVE = ATTACHMENT_TYPES.register("eve",
			() -> AttachmentType.serializable(() -> EveContainer.create(ConfigHandler.EVE_MAX_LEVEL.get(), Long.MAX_VALUE, Long.MAX_VALUE))
					.copyOnDeath()
					.build());

	public static IEveHolder getEve(Player player) {
		return player.getData(EVE);
	}
}
