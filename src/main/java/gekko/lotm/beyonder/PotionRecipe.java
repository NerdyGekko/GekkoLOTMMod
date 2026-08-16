package gekko.lotm.beyonder;

import gekko.lotm.GekkoLotmMod;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

/**
 * The recipe for a single Sequence's potion. Ingredients are stored as raw item ids rather
 * than resolved {@code Item} instances, so this class doesn't need to know which items exist
 * - resolve each id against the item registry wherever you actually implement brewing
 * (a recipe type, a custom cauldron/ritual block, whatever you build).
 */
public record PotionRecipe(Identifier id, List<Ingredient> ingredients, int brewingTimeTicks, String notes) {

    public record Ingredient(Identifier itemId, int count) {
        public static Ingredient of(Identifier itemId, int count) {
            return new Ingredient(itemId, count);
        }

        /** @param itemId a namespaced id string, e.g. {@code "minecraft:redstone"}. */
        public static Ingredient of(String itemId, int count) {
            int colon = itemId.indexOf(':');
            if (colon < 0) {
                throw new IllegalArgumentException("Expected \"namespace:path\", got \"" + itemId + "\"");
            }
            Identifier id = Identifier.fromNamespaceAndPath(itemId.substring(0, colon), itemId.substring(colon + 1));
            return new Ingredient(id, count);
        }
    }

    public static Builder builder(String path) {
        return new Builder(GekkoLotmMod.id(path));
    }

    public static Builder builder(Identifier id) {
        return new Builder(id);
    }

    public static final class Builder {
        private final Identifier id;
        private final List<Ingredient> ingredients = new ArrayList<>();
        private int brewingTimeTicks = 20 * 60; // 1 minute default - tune per recipe
        private String notes = "";

        private Builder(Identifier id) {
            this.id = id;
        }

        /** @param itemId a namespaced id string, e.g. {@code "minecraft:redstone"}. */
        public Builder ingredient(String itemId, int count) {
            ingredients.add(Ingredient.of(itemId, count));
            return this;
        }

        public Builder ingredient(Identifier itemId, int count) {
            ingredients.add(Ingredient.of(itemId, count));
            return this;
        }

        public Builder brewingTime(int ticks) {
            this.brewingTimeTicks = ticks;
            return this;
        }

        /** Free-text flavor/warning text, e.g. side effects of a botched brew. */
        public Builder notes(String notes) {
            this.notes = notes;
            return this;
        }

        public PotionRecipe build() {
            if (ingredients.isEmpty()) {
                throw new IllegalStateException(id + " has no ingredients");
            }
            return new PotionRecipe(id, List.copyOf(ingredients), brewingTimeTicks, notes);
        }
    }
}
