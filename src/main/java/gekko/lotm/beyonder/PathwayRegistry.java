package gekko.lotm.beyonder;

import net.minecraft.resources.Identifier;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A simple in-memory registry of every {@link Pathway} the mod knows about. Register each
 * Pathway once during mod init (see {@code GekkoLotmMod.onInitialize}); look it up anywhere
 * else by id.
 */
public final class PathwayRegistry {

    private static final Map<Identifier, Pathway> PATHWAYS = new LinkedHashMap<>();

    private PathwayRegistry() {
    }

    public static Pathway register(Pathway pathway) {
        PATHWAYS.put(pathway.id(), pathway);
        return pathway;
    }

    public static Pathway get(Identifier id) {
        return PATHWAYS.get(id);
    }

    public static Collection<Pathway> all() {
        return PATHWAYS.values();
    }
}
