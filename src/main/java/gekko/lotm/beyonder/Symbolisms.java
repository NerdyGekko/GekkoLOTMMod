package gekko.lotm.beyonder;

/**
 * Symbolism tags shared across more than one Pathway. Add to this list as you find concepts
 * that genuinely recur (e.g. most "mind"-adjacent Pathways might tag an ability with
 * {@link #MIND}); keep tags that only make sense for a single Pathway local to that
 * Pathway's own file instead, via {@code Symbolism.of("your_tag")}.
 */
public final class Symbolisms {

    public static final Symbolism PERCEPTION = Symbolism.of("perception");
    public static final Symbolism RITUAL = Symbolism.of("ritual");
    public static final Symbolism MIND = Symbolism.of("mind");
    public static final Symbolism CONCEALMENT = Symbolism.of("concealment");
    public static final Symbolism TRANSFORMATION = Symbolism.of("transformation");
    public static final Symbolism KNOWLEDGE = Symbolism.of("knowledge");
    public static final Symbolism PRINCIPLES = Symbolism.of("principles");
    public static final Symbolism EDUCATION = Symbolism.of("education");
    public static final Symbolism LEARNING = Symbolism.of("learning");
    public static final Symbolism ANALYSIS = Symbolism.of("analysis");
    public static final Symbolism SPIRIT_WORLD_MENTOR = Symbolism.of("spirit world mentor");

    private Symbolisms() {
    }
}
