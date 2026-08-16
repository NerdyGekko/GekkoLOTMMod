package gekko.lotm.beyonder;

import gekko.lotm.GekkoLotmMod;
import net.minecraft.resources.Identifier;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A "symbolism" tag that can be attached to any {@link Ability}.
 * <p>
 * Symbolism does not do anything by itself - it exists so that later systems (combo
 * detection, item/relic effects, other Pathways' abilities, whatever you build next) can
 * ask "does this Beyonder have an ability tagged X" without caring which Pathway or
 * Sequence granted it. Treat it the same way you would treat an {@code ItemTag}.
 * <p>
 * Instances are interned by {@link Identifier}, so two calls to {@code of(...)} with the
 * same id always return the same object and {@code ==}/{@code equals} both work.
 */
public final class Symbolism {

    private static final Map<Identifier, Symbolism> REGISTRY = new ConcurrentHashMap<>();

    private final Identifier id;

    private Symbolism(Identifier id) {
        this.id = id;
    }

    /** Get or create the Symbolism tag with this exact id. */
    public static Symbolism of(Identifier id) {
        return REGISTRY.computeIfAbsent(id, Symbolism::new);
    }

    /** Get or create a Symbolism tag under an explicit namespace, e.g. {@code of("gekko-lotm-mod", "fire")}. */
    public static Symbolism of(String namespace, String path) {
        return of(Identifier.fromNamespaceAndPath(namespace, path));
    }

    /** Get or create a Symbolism tag under this mod's own namespace. */
    public static Symbolism of(String path) {
        return of(GekkoLotmMod.id(path));
    }

    public Identifier id() {
        return id;
    }

    @Override
    public String toString() {
        return id.toString();
    }
}
