package gekko.lotm.beyonder;

/**
 * One of the ten rungs (9 down to 0) every Pathway is built from. Lower numbers are more
 * powerful - Sequence 0 is the strongest, Sequence 9 is the weakest (the first Sequence a
 * mortal reaches by brewing their first potion).
 * <p>
 * Instances are cached/interned - {@code SequenceLevel.of(n)} always returns the same
 * object for the same {@code n}, so {@code ==} is safe to use.
 */
public final class SequenceLevel implements Comparable<SequenceLevel> {

    private static final SequenceLevel[] VALUES = new SequenceLevel[10];

    static {
        for (int i = 0; i <= 9; i++) {
            VALUES[i] = new SequenceLevel(i);
        }
    }

    private final int level;

    private SequenceLevel(int level) {
        this.level = level;
    }

    public static SequenceLevel of(int level) {
        if (level < 0 || level > 9) {
            throw new IllegalArgumentException("Sequence level must be between 0 and 9, got " + level);
        }
        return VALUES[level];
    }

    /** 0-9. Remember: lower is stronger. */
    public int level() {
        return level;
    }

    /** True if this Sequence is more powerful than {@code other} (i.e. has a lower number). */
    public boolean isHigherThan(SequenceLevel other) {
        return this.level < other.level;
    }

    /** True if this Sequence is weaker than {@code other} (i.e. has a higher number). */
    public boolean isLowerThan(SequenceLevel other) {
        return this.level > other.level;
    }

    /** The next Sequence one step towards Sequence 0, or {@code null} if already there. */
    public SequenceLevel strengthenedBy(int steps) {
        int target = level - steps;
        return target < 0 ? null : of(target);
    }

    /** The Sequence one step back towards Sequence 9 (e.g. after losing control to madness), or {@code null} if already at 9. */
    public SequenceLevel weakenedBy(int steps) {
        int target = level + steps;
        return target > 9 ? null : of(target);
    }

    public Milestone milestone() {
        return Milestone.forLevel(level);
    }

    /** Sequence 4 and above (i.e. level <= 4) are all considered Demigods, regardless of their more specific {@link Milestone}. */
    public boolean isDemigodOrAbove() {
        return level <= 4;
    }

    @Override
    public int compareTo(SequenceLevel other) {
        // Ascending by raw level (9 ... 0). Use isHigherThan/isLowerThan for power comparisons.
        return Integer.compare(this.level, other.level);
    }

    @Override
    public String toString() {
        return "Sequence " + level;
    }
}
