package gekko.lotm.beyonder;

import gekko.lotm.GekkoLotmMod;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * A single Beyonder ability belonging to one Sequence of one Pathway.
 * <p>
 * Every ability is exactly one of three shapes:
 * <ul>
 *     <li>{@link Passive} - always on, costs no Spirituality, just ticks.</li>
 *     <li>{@link Instant} - spends a flat amount of Spirituality once, the moment it activates.</li>
 *     <li>{@link Channeled} - spends Spirituality once to start, then drains more at a fixed
 *     interval for as long as it stays active (turns itself off if Spirituality runs out).</li>
 * </ul>
 * Build one with {@link #passive}, {@link #instant} or {@link #channeled} and hand the
 * result to {@link SequenceDefinition.Builder#ability}.
 */
public sealed interface Ability permits Ability.Passive, Ability.Instant, Ability.Channeled {

    Identifier id();

    String name();

    String description();

    List<Symbolism> symbolism();

    static PassiveBuilder passive(String path) {
        return new PassiveBuilder(GekkoLotmMod.id(path));
    }

    static InstantBuilder instant(String path) {
        return new InstantBuilder(GekkoLotmMod.id(path));
    }

    static ChanneledBuilder channeled(String path) {
        return new ChanneledBuilder(GekkoLotmMod.id(path));
    }

    // -------------------------------------------------------------------------------------
    // Passive
    // -------------------------------------------------------------------------------------

    record Passive(Identifier id, String name, String description, List<Symbolism> symbolism,
                    Consumer<AbilityContext> onTick) implements Ability {
    }

    final class PassiveBuilder {
        private final Identifier id;
        private String name = "";
        private String description = "";
        private final List<Symbolism> symbolism = new ArrayList<>();
        private Consumer<AbilityContext> onTick = ctx -> {
        };

        private PassiveBuilder(Identifier id) {
            this.id = id;
        }

        public PassiveBuilder name(String name) {
            this.name = name;
            return this;
        }

        public PassiveBuilder description(String description) {
            this.description = description;
            return this;
        }

        public PassiveBuilder symbolism(Symbolism... tags) {
            symbolism.addAll(List.of(tags));
            return this;
        }

        /** Runs every tick this ability is unlocked and its owner is in the world. */
        public PassiveBuilder onTick(Consumer<AbilityContext> onTick) {
            this.onTick = onTick;
            return this;
        }

        public Passive build() {
            return new Passive(id, name, description, List.copyOf(symbolism), onTick);
        }
    }

    // -------------------------------------------------------------------------------------
    // Instant - spends Spirituality once
    // -------------------------------------------------------------------------------------

    record Instant(Identifier id, String name, String description, List<Symbolism> symbolism,
                    int spiritualityCost, Consumer<AbilityContext> onActivate) implements Ability {
    }

    final class InstantBuilder {
        private final Identifier id;
        private String name = "";
        private String description = "";
        private final List<Symbolism> symbolism = new ArrayList<>();
        private int cost = 0;
        private Consumer<AbilityContext> onActivate = ctx -> {
        };

        private InstantBuilder(Identifier id) {
            this.id = id;
        }

        public InstantBuilder name(String name) {
            this.name = name;
            return this;
        }

        public InstantBuilder description(String description) {
            this.description = description;
            return this;
        }

        public InstantBuilder symbolism(Symbolism... tags) {
            symbolism.addAll(List.of(tags));
            return this;
        }

        /** Spirituality deducted once, the moment the ability is used. */
        public InstantBuilder cost(int spiritualityCost) {
            this.cost = spiritualityCost;
            return this;
        }

        /** Runs once, after the Spirituality cost has already been successfully deducted. */
        public InstantBuilder onActivate(Consumer<AbilityContext> onActivate) {
            this.onActivate = onActivate;
            return this;
        }

        public Instant build() {
            return new Instant(id, name, description, List.copyOf(symbolism), cost, onActivate);
        }
    }

    // -------------------------------------------------------------------------------------
    // Channeled - spends Spirituality over time while active
    // -------------------------------------------------------------------------------------

    record Channeled(Identifier id, String name, String description, List<Symbolism> symbolism,
                      int activationCost, int upkeepCost, int upkeepIntervalTicks,
                      Consumer<AbilityContext> onStart, Consumer<AbilityContext> onUpkeepTick,
                      Consumer<AbilityContext> onEnd) implements Ability {
    }

    final class ChanneledBuilder {
        private final Identifier id;
        private String name = "";
        private String description = "";
        private final List<Symbolism> symbolism = new ArrayList<>();
        private int activationCost = 0;
        private int upkeepCost = 1;
        private int upkeepIntervalTicks = 20; // once per second by default
        private Consumer<AbilityContext> onStart = ctx -> {
        };
        private Consumer<AbilityContext> onUpkeepTick = ctx -> {
        };
        private Consumer<AbilityContext> onEnd = ctx -> {
        };

        private ChanneledBuilder(Identifier id) {
            this.id = id;
        }

        public ChanneledBuilder name(String name) {
            this.name = name;
            return this;
        }

        public ChanneledBuilder description(String description) {
            this.description = description;
            return this;
        }

        public ChanneledBuilder symbolism(Symbolism... tags) {
            symbolism.addAll(List.of(tags));
            return this;
        }

        /** Spirituality deducted once, the moment the ability starts. */
        public ChanneledBuilder activationCost(int cost) {
            this.activationCost = cost;
            return this;
        }

        /** Spirituality deducted every {@link #upkeepInterval}, for as long as the ability stays active. */
        public ChanneledBuilder upkeepCost(int cost) {
            this.upkeepCost = cost;
            return this;
        }

        public ChanneledBuilder upkeepInterval(int ticks) {
            this.upkeepIntervalTicks = ticks;
            return this;
        }

        public ChanneledBuilder onStart(Consumer<AbilityContext> onStart) {
            this.onStart = onStart;
            return this;
        }

        public ChanneledBuilder onUpkeepTick(Consumer<AbilityContext> onUpkeepTick) {
            this.onUpkeepTick = onUpkeepTick;
            return this;
        }

        /** Runs when the ability ends, whether by choice or because Spirituality ran out. */
        public ChanneledBuilder onEnd(Consumer<AbilityContext> onEnd) {
            this.onEnd = onEnd;
            return this;
        }

        public Channeled build() {
            return new Channeled(id, name, description, List.copyOf(symbolism), activationCost, upkeepCost,
                    upkeepIntervalTicks, onStart, onUpkeepTick, onEnd);
        }
    }
}
