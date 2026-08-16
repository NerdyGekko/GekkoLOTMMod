package gekko.lotm.beyonder;

import gekko.lotm.GekkoLotmMod;
import net.minecraft.resources.Identifier;

import java.util.function.UnaryOperator;

/**
 * A complete Beyonder pathway: an id/name/description plus all ten {@link SequenceDefinition}s
 * (Sequence 9 down to Sequence 0). Build one with {@link #builder} - see
 * {@code gekko.lotm.beyonder.example.ExamplePathway} for a fully worked template.
 */
public final class Pathway {

    private final Identifier id;
    private final String name;
    private final String description;
    private final SequenceDefinition[] sequences; // index = level, 0-9

    private Pathway(Identifier id, String name, String description, SequenceDefinition[] sequences) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sequences = sequences;
    }

    public Identifier id() {
        return id;
    }

    public String name() {
        return name;
    }

    public String description() {
        return description;
    }

    public SequenceDefinition sequence(SequenceLevel level) {
        return sequences[level.level()];
    }

    public SequenceDefinition sequence(int level) {
        return sequences[level];
    }

    /** Builds a Pathway namespaced under this mod's own id, e.g. {@code "gekko-lotm-mod:example"}. */
    public static Builder builder(String path) {
        return new Builder(GekkoLotmMod.id(path));
    }

    public static Builder builder(Identifier id) {
        return new Builder(id);
    }

    public static final class Builder {
        private final Identifier id;
        private String name = "";
        private String description = "";
        private final SequenceDefinition[] sequences = new SequenceDefinition[10];

        private Builder(Identifier id) {
            this.id = id;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Defines one Sequence, 9 down to 0. Call this ten times, once per level - {@link #build}
         * will refuse to build a Pathway that's missing any of them.
         */
        public Builder sequence(int level, UnaryOperator<SequenceDefinition.Builder> config) {
            SequenceDefinition definition = config.apply(SequenceDefinition.builder(SequenceLevel.of(level))).build();
            sequences[level] = definition;
            return this;
        }

        public Pathway build() {
            for (int i = 0; i <= 9; i++) {
                if (sequences[i] == null) {
                    throw new IllegalStateException(id + " is missing Sequence " + i);
                }
            }
            return new Pathway(id, name, description, sequences);
        }
    }
}
