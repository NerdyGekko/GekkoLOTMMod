package gekko.lotm.beyonder;

/**
 * The rules engine for {@link BeyonderState}: becoming a Beyonder, advancing/being forced
 * back a Sequence, spending and restoring Spirituality, and gaining/losing madness. Nothing
 * here touches Minecraft directly, so it's easy to unit test and easy to reuse from
 * abilities, potions, GUIs, commands, wherever.
 */
public final class BeyonderProgression {

    /** Madness (0-100) at which a Beyonder loses control of themselves. */
    public static final float MADNESS_BREAK_THRESHOLD = 100f;

    /** Acting (0-100) required before it's safe to advance out of a Sequence, unless a Sequence overrides it. */
    public static final float DEFAULT_ACTING_REQUIREMENT = 100f;

    /**
     * Madness inflicted on a Beyonder who forces an advancement without full Acting.
     * TODO: tune this (and/or add extra consequences - short-term debuffs, a chance of the
     * advancement simply failing outright, etc) once you've decided how punishing this
     * should feel.
     */
    public static final float FORCED_ADVANCEMENT_MADNESS_PENALTY = 40f;

    /**
     * Madness a Beyonder is left with immediately after losing control.
     * TODO: tune this, and consider hooking in extra effects (blackout, hostile takeover of
     * the player's actions, temporary memory loss, etc) at the point marked below.
     */
    public static final float POST_BREAK_MADNESS = 50f;

    private BeyonderProgression() {
    }

    /** Consume the Sequence 9 potion and become a Beyonder on the given Pathway. */
    public static void becomeBeyonder(BeyonderState state, Pathway pathway) {
        state.setPathwayId(pathway.id());
        state.setBeyonder(true);
        state.setSequenceLevel(9);
        state.setActing(0f);
        state.setMadness(0f);
        state.setSpirituality(0f);
    }

    public static int maxSpirituality(BeyonderState state, Pathway pathway) {
        SequenceDefinition current = pathway.sequence(state.getSequenceLevel());
        return current.baseSpiritualityCap() + state.getBonusSpiritualityCap();
    }

    public static boolean trySpendSpirituality(BeyonderState state, Pathway pathway, int amount) {
        if (state.getSpirituality() < amount) {
            return false;
        }
        state.setSpirituality(state.getSpirituality() - amount);
        return true;
    }

    public static void restoreSpirituality(BeyonderState state, Pathway pathway, int amount) {
        int max = maxSpirituality(state, pathway);
        state.setSpirituality(Math.min(max, state.getSpirituality() + amount));
    }

    /**
     * Attempts to advance one Sequence closer to 0. If Acting hasn't reached the current
     * Sequence's requirement, the advancement still happens - but it's unstable, and the
     * Beyonder is punished with a madness spike (see {@link #FORCED_ADVANCEMENT_MADNESS_PENALTY}).
     * Assumes the caller has already handled brewing/consuming the next potion; this method
     * only governs the Sequence/Acting/Madness side of things.
     */
    public static AdvanceResult attemptAdvance(BeyonderState state, Pathway pathway) {
        if (!state.isBeyonder()) {
            return AdvanceResult.NOT_A_BEYONDER;
        }
        if (state.getSequenceLevel() == 0) {
            return AdvanceResult.ALREADY_AT_SEQUENCE_ZERO;
        }

        SequenceDefinition current = pathway.sequence(state.getSequenceLevel());
        int nextLevel = state.getSequenceLevel() - 1;
        boolean actingReady = state.getActing() >= current.actingRequirement();

        state.setSequenceLevel(nextLevel);
        state.setActing(0f);
        state.setSpirituality(0f);

        if (!actingReady) {
            addMadness(state, FORCED_ADVANCEMENT_MADNESS_PENALTY);
            return AdvanceResult.FORCED_UNSTABLE;
        }
        return AdvanceResult.SUCCESS;
    }

    /** Adds (or, with a negative amount, removes) madness, clamped to 0-100. Triggers {@link #loseControl} at the threshold. */
    public static void addMadness(BeyonderState state, float amount) {
        float updated = Math.max(0f, Math.min(100f, state.getMadness() + amount));
        state.setMadness(updated);
        if (updated >= MADNESS_BREAK_THRESHOLD) {
            loseControl(state);
        }
    }

    public static void reduceMadness(BeyonderState state, float amount) {
        addMadness(state, -amount);
    }

    /** Losing control: the Beyonder is knocked back one Sequence (e.g. 7 -> 8), capped at Sequence 9. */
    private static void loseControl(BeyonderState state) {
        if (state.getSequenceLevel() < 9) {
            state.setSequenceLevel(state.getSequenceLevel() + 1);
        }
        state.setMadness(POST_BREAK_MADNESS);
        // TODO: fire an event/callback here for the actual "losing control" experience -
        // blackout, AI taking over the player's actions for a while, dropped items,
        // memory loss, whatever fits. This class only owns the numbers.
    }

    public enum AdvanceResult {
        SUCCESS,
        FORCED_UNSTABLE,
        NOT_A_BEYONDER,
        ALREADY_AT_SEQUENCE_ZERO
    }
}
