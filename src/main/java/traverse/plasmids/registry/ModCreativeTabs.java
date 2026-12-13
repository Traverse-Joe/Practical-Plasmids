package traverse.plasmids.registry;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredRegister;
import traverse.plasmids.Globals;

public class ModCreativeTabs {

	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Globals.MODID);

	public static final Supplier<CreativeModeTab> TAB_PRACTICAL_PLASMIDS = CREATIVE_MODE_TABS.register("plasmids", () -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.plasmids"))
			.icon(() -> ModItems.EVE_HYPO.get().getDefaultInstance())
			.displayItems((parameters, output) -> ModItems.ITEMS.getEntries().forEach(item -> output.accept(item.get())))
			.build());
}
