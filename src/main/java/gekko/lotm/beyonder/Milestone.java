package gekko.lotm.beyonder;

/**
 * The narrative "tier" a Sequence belongs to, purely for flavor/UI purposes (title screens,
 * chat messages, etc). This is independent of the "Demigod" umbrella term - see
 * {@link SequenceLevel#isDemigodOrAbove()} for that, since every tier below covers a subset
 * of Sequences that are all also Demigods.
 * <p>
 * Sequence 9-5: no special title ({@link #NONE}).
 * Sequence 4-3: {@link #SAINT}.
 * Sequence 2-1: {@link #ANGEL}.
 * Sequence 0: {@link #TRUE_GOD}.
 */
public enum Milestone {
    NONE(null),
    SAINT("Saint"),
    ANGEL("Angel"),
    TRUE_GOD("True God");

    private final String displayName;

    Milestone(String displayName) {
        this.displayName = displayName;
    }

    /** Human-readable name, or {@code null} for {@link #NONE}. */
    public String displayName() {
        return displayName;
    }

    static Milestone forLevel(int level) {
        if (level == 0) {
            return TRUE_GOD;
        }
        if (level <= 2) {
            return ANGEL;
        }
        if (level <= 4) {
            return SAINT;
        }
        return NONE;
    }
}
