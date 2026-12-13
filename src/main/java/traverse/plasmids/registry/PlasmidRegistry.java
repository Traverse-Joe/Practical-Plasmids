package traverse.plasmids.registry;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import org.jspecify.annotations.Nullable;

import traverse.plasmids.api.IPlasmid;
import traverse.plasmids.exceptions.PlasmidRegistryException;

public class PlasmidRegistry {

	private static final Map<String, IPlasmid> PLASMIDS = new LinkedHashMap<>();

	public static void register(String id, IPlasmid plasmid) {
		if (PLASMIDS.containsKey(id) || PLASMIDS.containsValue(plasmid)) {
			throw new PlasmidRegistryException("Plasmid " + id + " is already registered");
		}
		PLASMIDS.put(id, plasmid);
	}

	public static @Nullable IPlasmid get(String id) {
		return PLASMIDS.get(id);
	}

	public static Map<String, IPlasmid> getAll() {
		return Collections.unmodifiableMap(PLASMIDS);
	}
}
