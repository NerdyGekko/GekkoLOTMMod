package gekko.lotm.beyonder;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Per-player Beyonder progress. Attach one instance to each player (see
 * {@link BeyonderAttachments}) and let it ride along with them, saved to their player data via
 * {@link #CODEC}.
 * <p>
 * This class is deliberately just data + accessors - all the *rules* about how these numbers
 * are allowed to change (advancing Sequences, gaining/losing madness, spending Spirituality)
 * live in {@link BeyonderProgression}, so this class never needs to know about Minecraft,
 * Pathways, or anything else. Mutate it through that class rather than these setters directly
 * wherever the rules matter (they mostly do).
 */
public final class BeyonderState {

    /**
     * Kept mutable (rather than a record) so {@link BeyonderProgression} can keep updating one
     * instance in place instead of everyone having to re-fetch/re-store a new value from the
     * attachment on every change - {@code RecordCodecBuilder} doesn't actually require a record,
     * just a factory method, which {@link #fromParts} provides.
     */
    public static final Codec<BeyonderState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Identifier.CODEC.optionalFieldOf("pathway_id").forGetter(s -> Optional.ofNullable(s.pathwayId)),
            Codec.BOOL.fieldOf("beyonder").forGetter(s -> s.beyonder),
            Codec.INT.fieldOf("sequence_level").forGetter(s -> s.sequenceLevel),
            Codec.FLOAT.fieldOf("spirituality").forGetter(s -> s.spirituality),
            Codec.INT.fieldOf("bonus_spirituality_cap").forGetter(s -> s.bonusSpiritualityCap),
            Codec.FLOAT.fieldOf("madness").forGetter(s -> s.madness),
            Codec.FLOAT.fieldOf("acting").forGetter(s -> s.acting),
            Identifier.CODEC.listOf().fieldOf("unlocked_abilities").forGetter(s -> List.copyOf(s.unlockedAbilities))
    ).apply(instance, BeyonderState::fromParts));

    private Identifier pathwayId;
    private boolean beyonder = false;
    private int sequenceLevel = 9;

    private float spirituality = 0f;
    private int bonusSpiritualityCap = 0;

    /** 0-100. At 100, the Beyonder loses control - see {@link BeyonderProgression#addMadness}. */
    private float madness = 0f;

    /** 0-100. Must be 100 before it's safe to advance out of the current Sequence. */
    private float acting = 0f;

    private final Set<Identifier> unlockedAbilities = new HashSet<>();

    public static BeyonderState mortal() {
        return new BeyonderState();
    }

    private static BeyonderState fromParts(Optional<Identifier> pathwayId, boolean beyonder, int sequenceLevel,
                                            float spirituality, int bonusSpiritualityCap, float madness,
                                            float acting, List<Identifier> unlockedAbilities) {
        BeyonderState state = new BeyonderState();
        state.pathwayId = pathwayId.orElse(null);
        state.beyonder = beyonder;
        state.sequenceLevel = sequenceLevel;
        state.spirituality = spirituality;
        state.bonusSpiritualityCap = bonusSpiritualityCap;
        state.madness = madness;
        state.acting = acting;
        state.unlockedAbilities.addAll(unlockedAbilities);
        return state;
    }

    public Identifier getPathwayId() {
        return pathwayId;
    }

    public void setPathwayId(Identifier pathwayId) {
        this.pathwayId = pathwayId;
    }

    public boolean isBeyonder() {
        return beyonder;
    }

    public void setBeyonder(boolean beyonder) {
        this.beyonder = beyonder;
    }

    public int getSequenceLevel() {
        return sequenceLevel;
    }

    public void setSequenceLevel(int sequenceLevel) {
        this.sequenceLevel = sequenceLevel;
    }

    public float getSpirituality() {
        return spirituality;
    }

    public void setSpirituality(float spirituality) {
        this.spirituality = spirituality;
    }

    public int getBonusSpiritualityCap() {
        return bonusSpiritualityCap;
    }

    public void setBonusSpiritualityCap(int bonusSpiritualityCap) {
        this.bonusSpiritualityCap = bonusSpiritualityCap;
    }

    /** Permanently raises this Beyonder's Spirituality cap beyond their Sequence's base value - e.g. from a relic or talent. */
    public void addBonusSpiritualityCap(int amount) {
        this.bonusSpiritualityCap += amount;
    }

    public float getMadness() {
        return madness;
    }

    public void setMadness(float madness) {
        this.madness = madness;
    }

    public float getActing() {
        return acting;
    }

    public void setActing(float acting) {
        this.acting = acting;
    }

    public Set<Identifier> getUnlockedAbilities() {
        return unlockedAbilities;
    }

    public boolean hasUnlocked(Identifier abilityId) {
        return unlockedAbilities.contains(abilityId);
    }
}
