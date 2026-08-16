package gekko.lotm.beyonder;

import gekko.lotm.GekkoLotmMod;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.world.entity.player.Player;

/**
 * Registers the {@link BeyonderState} data attachment - Fabric's mechanism for hanging typed,
 * persistent data off a game object. Once registered, any {@link Player} has one attached
 * automatically (see {@link #of}), and it's saved/loaded with that player for free.
 * <p>
 * Call {@link #init()} once from {@code GekkoLotmMod.onInitialize} so this class - and
 * therefore the field below - actually gets loaded; a static field nobody references never runs
 * its initializer.
 */
public final class BeyonderAttachments {

    public static final AttachmentType<BeyonderState> BEYONDER_STATE = AttachmentRegistry.create(
            GekkoLotmMod.id("beyonder_state"),
            builder -> builder
                    // Serialize with BeyonderState.CODEC so progress survives logout/relog and world saves.
                    .persistent(BeyonderState.CODEC)
                    // A fresh player gets a mortal BeyonderState instead of null, so callers never
                    // need a null check.
                    .initializer(BeyonderState::mortal)
                    // Dying should not wipe a player's Beyonder progress.
                    .copyOnDeath());

    private BeyonderAttachments() {
    }

    /** Forces this class to load, and with it, the static registration above. */
    public static void init() {
    }

    /** The given player's Beyonder progress - never null, created on first access. */
    public static BeyonderState of(Player player) {
        return player.getAttachedOrCreate(BEYONDER_STATE);
    }
}
