package traverse.plasmids;

import net.minecraft.resources.Identifier;

public class Globals {

	public static final String MODID = "plasmids";
	public static final String MODNAME = "Practical Plasmids";

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MODID, path);
	}
}
