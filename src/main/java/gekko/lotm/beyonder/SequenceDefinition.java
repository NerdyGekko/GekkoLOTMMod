package gekko.lotm.beyonder;

import java.util.ArrayList;
import java.util.List;

/**
 * Everything that belongs to one Sequence (9-0) of one Pathway: its title, its potion
 * recipe, its Spirituality cap, and the abilities it grants.
 */
public record SequenceDefinition(
        SequenceLevel level,
        String title,
        String description,
        int baseSpiritualityCap,
        PotionRecipe potionRecipe,
        List<Ability> abilities,
        float actingRequirement
) {

    /** Convenience passthrough - see {@link SequenceLevel#milestone()}. */
    public Milestone milestone() {
        return level.milestone();
    }

    /** Convenience passthrough - see {@link SequenceLevel#isDemigodOrAbove()}. */
    public boolean isDemigodOrAbove() {
        return level.isDemigodOrAbove();
    }

    public static Builder builder(SequenceLevel level) {
        return new Builder(level);
    }

    public static final class Builder {
        private final SequenceLevel level;
        private String title = "";
        private String description = "";
        private int baseSpiritualityCap = 100;
        private PotionRecipe potionRecipe;
        private final List<Ability> abilities = new ArrayList<>();
        private float actingRequirement = BeyonderProgression.DEFAULT_ACTING_REQUIREMENT;

        private Builder(SequenceLevel level) {
            this.level = level;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The base Spirituality cap for a Beyonder at this Sequence, before any
         * pathway-specific bonuses (relics, talents, etc - see
         * {@link BeyonderState#addBonusSpiritualityCap}) are added on top. This is expected
         * to differ significantly between Pathways, and to increase as the Sequence gets
         * stronger (lower number).
         */
        public Builder spiritualityCap(int cap) {
            this.baseSpiritualityCap = cap;
            return this;
        }

        public Builder potionRecipe(PotionRecipe recipe) {
            this.potionRecipe = recipe;
            return this;
        }

        public Builder ability(Ability ability) {
            this.abilities.add(ability);
            return this;
        }

        // These three overloads let an ability be added straight off its builder, without
        // an explicit .build() call, e.g. .ability(Ability.passive("x").name("X").onTick(...))

        public Builder ability(Ability.PassiveBuilder builder) {
            return ability(builder.build());
        }

        public Builder ability(Ability.InstantBuilder builder) {
            return ability(builder.build());
        }

        public Builder ability(Ability.ChanneledBuilder builder) {
            return ability(builder.build());
        }

        /**
         * Acting (0-100) required while at this Sequence before it's safe to advance to the
         * next one. Defaults to {@value BeyonderProgression#DEFAULT_ACTING_REQUIREMENT}; only
         * override this if a specific Sequence in your Pathway should behave differently.
         */
        public Builder actingRequirement(float percent) {
            this.actingRequirement = percent;
            return this;
        }

        public SequenceDefinition build() {
            if (potionRecipe == null) {
                throw new IllegalStateException(level + " has no potion recipe");
            }
            return new SequenceDefinition(level, title, description, baseSpiritualityCap, potionRecipe,
                    List.copyOf(abilities), actingRequirement);
        }
    }
}
