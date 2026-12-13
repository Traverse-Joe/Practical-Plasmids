package traverse.plasmids.registry;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ConfigHandler {

	private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder().push("options");

	public static final ModConfigSpec.IntValue EVE_USAGE_PER_INCINERATE = BUILDER
			.comment("How much EVE to consume per use of the Incinerate Plasmid")
			.defineInRange("eveUsagePerIncinerate", 10, 0, Integer.MAX_VALUE);
	public static final ModConfigSpec.IntValue EVE_USAGE_PER_FREEZE = BUILDER
			.comment("How much EVE to consume per use of the Freeze Plasmid")
			.defineInRange("eveUsagePerFreeze", 20, 0, Integer.MAX_VALUE);
	public static final ModConfigSpec.IntValue EVE_USAGE_PER_CYCLONE_TRAP = BUILDER
			.comment("How much EVE to consume per use of the Cyclone Trap Plasmid")
			.defineInRange("eveUsagePerCycloneTrap", 30, 0, Integer.MAX_VALUE);
	public static final ModConfigSpec.IntValue EVE_USAGE_PER_ORION_SUN = BUILDER
			.comment("How much EVE to consume per use of the Orion Sun Plasmid")
			.defineInRange("eveUsagePerOrionSun", 5, 0, Integer.MAX_VALUE);
	public static final ModConfigSpec.IntValue EVE_USAGE_PER_SONIC_BOOM = BUILDER
			.comment("How much EVE to consume per use of the Sonic Boom Plasmid")
			.defineInRange("eveUsagePerSonicBoom", 10, 0, Integer.MAX_VALUE);
	public static final ModConfigSpec.IntValue EVE_MAX_LEVEL = BUILDER
			.comment("The MAX amount of EVE a player can have on them")
			.defineInRange("eveMaxLevel", 10000, 0, Integer.MAX_VALUE);

	public static final ModConfigSpec SPEC = BUILDER.pop().build();
}
