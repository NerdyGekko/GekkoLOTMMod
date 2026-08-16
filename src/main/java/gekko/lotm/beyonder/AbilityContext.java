package gekko.lotm.beyonder;

import net.minecraft.world.entity.player.Player;

/**
 * Everything an ability's effect callback ({@code onTick}, {@code onActivate},
 * {@code onStart}/{@code onUpkeepTick}/{@code onEnd}) needs at the moment it runs.
 * <p>
 * Implement this wherever you actually invoke abilities (a keybind handler, an item's use
 * method, a server tick loop for passives) by wiring it up to the real {@link Player} and
 * that player's {@link BeyonderState}/{@link Pathway}.
 */
public interface AbilityContext {

    Player player();

    BeyonderState state();

    Pathway pathway();

    default boolean spendSpirituality(int amount) {
        return BeyonderProgression.trySpendSpirituality(state(), pathway(), amount);
    }

    default void restoreSpirituality(int amount) {
        BeyonderProgression.restoreSpirituality(state(), pathway(), amount);
    }

    default void addMadness(float amount) {
        BeyonderProgression.addMadness(state(), amount);
    }

    default void reduceMadness(float amount) {
        BeyonderProgression.reduceMadness(state(), amount);
    }
}
