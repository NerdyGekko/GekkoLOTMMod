package gekko.lotm.beyonder.example;

import gekko.lotm.beyonder.Ability;
import gekko.lotm.beyonder.Pathway;
import gekko.lotm.beyonder.PotionRecipe;
import gekko.lotm.beyonder.Symbolism;
import gekko.lotm.beyonder.Symbolisms;

/**
 * A fully worked, throwaway Pathway - "The Cartographer" - used only as a template. It is
 * never registered by the mod (see the comment in {@code GekkoLotmMod.onInitialize}), so
 * feel free to leave this file around for reference while you build the real 22.
 * <p>
 * What this file demonstrates, sequence by sequence:
 * <ul>
 *     <li>Sequence 9 - the minimum viable Sequence: one of each ability subtype, a potion recipe, a Spirituality cap.</li>
 *     <li>Sequence 8 - reusing a shared {@link Symbolisms} tag alongside a Pathway-specific one.</li>
 *     <li>Sequences 7-5 - the same pattern repeated; this is the bulk of any real Pathway.</li>
 *     <li>Sequence 4 - the first Demigod/Saint Sequence (see {@code Milestone}) - nothing
 *     mechanically different is required here, {@code SequenceLevel} derives the title
 *     automatically, but it's a natural point to make abilities noticeably stronger.</li>
 *     <li>Sequence 3 - still Saint.</li>
 *     <li>Sequence 2 - Angel.</li>
 *     <li>Sequence 1 - still Angel.</li>
 *     <li>Sequence 0 - True God: the Pathway's namesake Sequence, multiple passives.</li>
 * </ul>
 */
public final class ExamplePathway {

    // Symbolism tags specific to this one Pathway live here, not in the shared Symbolisms
    // class, because nothing else needs them.
    private static final Symbolism WAYFINDING = Symbolism.of("example_wayfinding");
    private static final Symbolism THRESHOLD = Symbolism.of("example_threshold");

    private ExamplePathway() {
    }

    public static Pathway build() {
        return Pathway.builder("example_cartographer")
                .name("The Cartographer (Example)")
                .description("A throwaway Pathway about maps, wayfinding and hidden paths - "
                        + "used only as a template for building the real 22.")

                .sequence(9, seq -> seq
                        .title("Wayfarer")
                        .description("Never truly lost; the world's roads seem to bend slightly to meet them.")
                        .spiritualityCap(50)
                        .potionRecipe(PotionRecipe.builder("example_seq9_potion")
                                .ingredient("minecraft:paper", 4)
                                .ingredient("minecraft:compass", 1)
                                .ingredient("minecraft:glass_bottle", 1)
                                .brewingTime(20 * 60 * 5) // 5 minutes
                                .notes("A mundane brew - mild nausea if botched, nothing worse.")
                                .build())
                        .ability(Ability.passive("example_keen_direction")
                                .name("Keen Direction")
                                .description("Always know roughly which way is home.")
                                .symbolism(Symbolisms.PERCEPTION, WAYFINDING)
                                .onTick(ctx -> {
                                    // TODO: real effect - this stub only proves the wiring works.
                                }))
                        .ability(Ability.instant("example_quick_step")
                                .name("Quick Step")
                                .description("A short, unnaturally direct dash towards a chosen point.")
                                .symbolism(WAYFINDING)
                                .cost(10)
                                .onActivate(ctx -> {
                                    // TODO: real effect - e.g. a short teleport/dash.
                                }))
                        .ability(Ability.channeled("example_steady_course")
                                .name("Steady Course")
                                .description("Resist being turned around, shoved off course, or disoriented.")
                                .symbolism(WAYFINDING)
                                .activationCost(5)
                                .upkeepCost(1)
                                .upkeepInterval(20 * 5) // every 5 seconds
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                .sequence(8, seq -> seq
                        .title("Trailblazer")
                        .description("Can read terrain like a page of text; the land itself starts to feel legible.")
                        .spiritualityCap(80)
                        .potionRecipe(PotionRecipe.builder("example_seq8_potion")
                                .ingredient("minecraft:map", 1)
                                .ingredient("minecraft:redstone", 4)
                                .ingredient("minecraft:string", 2)
                                .brewingTime(20 * 60 * 8)
                                .build())
                        .ability(Ability.passive("example_read_the_land")
                                .name("Read the Land")
                                .description("Sense the shape of nearby terrain, even unseen.")
                                .symbolism(Symbolisms.PERCEPTION)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.instant("example_mark_the_path")
                                .name("Mark the Path")
                                .description("Leave an invisible waypoint that can be sensed later.")
                                .symbolism(WAYFINDING)
                                .cost(15)
                                .onActivate(ctx -> {
                                }))
                        .ability(Ability.channeled("example_hidden_trail")
                                .name("Hidden Trail")
                                .description("Leave no tracks, scent, or trace of passage while channeling.")
                                .symbolism(Symbolisms.CONCEALMENT)
                                .activationCost(10)
                                .upkeepCost(2)
                                .upkeepInterval(20 * 5)
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                .sequence(7, seq -> seq
                        .title("Pathfinder")
                        .description("Shortcuts and hidden doors seem to present themselves more readily.")
                        .spiritualityCap(120)
                        .potionRecipe(PotionRecipe.builder("example_seq7_potion")
                                .ingredient("minecraft:ender_pearl", 1)
                                .ingredient("minecraft:amethyst_shard", 2)
                                .brewingTime(20 * 60 * 10)
                                .build())
                        .ability(Ability.passive("example_sense_shortcuts")
                                .name("Sense Shortcuts")
                                .description("Feel a faint pull towards the shortest safe route.")
                                .symbolism(WAYFINDING)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.instant("example_open_threshold")
                                .name("Open Threshold")
                                .description("Briefly treat a wall or barrier as a passable threshold.")
                                .symbolism(THRESHOLD)
                                .cost(25)
                                .onActivate(ctx -> {
                                }))
                        .ability(Ability.channeled("example_borrowed_route")
                                .name("Borrowed Route")
                                .description("Move along a path only they can currently see.")
                                .symbolism(WAYFINDING, THRESHOLD)
                                .activationCost(15)
                                .upkeepCost(3)
                                .upkeepInterval(20 * 4)
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                .sequence(6, seq -> seq
                        .title("Surveyor")
                        .description("Can hold an entire region's layout in mind at once, near-perfectly.")
                        .spiritualityCap(170)
                        .potionRecipe(PotionRecipe.builder("example_seq6_potion")
                                .ingredient("minecraft:spyglass", 1)
                                .ingredient("minecraft:echo_shard", 1)
                                .brewingTime(20 * 60 * 12)
                                .build())
                        .ability(Ability.passive("example_perfect_recall")
                                .name("Cartographer's Recall")
                                .description("Never forget a layout once mapped.")
                                .symbolism(Symbolisms.MIND)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.instant("example_reveal_map")
                                .name("Reveal Map")
                                .description("Instantly sketch a rough map of the surrounding area.")
                                .symbolism(Symbolisms.PERCEPTION)
                                .cost(30)
                                .onActivate(ctx -> {
                                }))
                        .ability(Ability.channeled("example_wardens_watch")
                                .name("Warden's Watch")
                                .description("Continuously track every creature moving through a surveyed area.")
                                .symbolism(Symbolisms.PERCEPTION)
                                .activationCost(20)
                                .upkeepCost(4)
                                .upkeepInterval(20 * 4)
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                .sequence(5, seq -> seq
                        .title("Chartmaker")
                        .description("Their maps start to become more than paper - a chart can nudge reality to match it.")
                        .spiritualityCap(230)
                        .potionRecipe(PotionRecipe.builder("example_seq5_potion")
                                .ingredient("minecraft:heart_of_the_sea", 1)
                                .ingredient("minecraft:nautilus_shell", 2)
                                .brewingTime(20 * 60 * 15)
                                .build())
                        .ability(Ability.passive("example_living_map")
                                .name("Living Map")
                                .description("A carried map slowly updates itself to match reality.")
                                .symbolism(WAYFINDING, Symbolisms.TRANSFORMATION)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.instant("example_fold_distance")
                                .name("Fold Distance")
                                .description("Treat two marked points as adjacent for a single step.")
                                .symbolism(THRESHOLD)
                                .cost(45)
                                .onActivate(ctx -> {
                                }))
                        .ability(Ability.channeled("example_drawn_boundary")
                                .name("Drawn Boundary")
                                .description("Sketch a boundary in the air that nothing may cross uninvited.")
                                .symbolism(THRESHOLD)
                                .activationCost(30)
                                .upkeepCost(6)
                                .upkeepInterval(20 * 3)
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                // Sequence 4 and stronger are Demigods (SequenceLevel#isDemigodOrAbove); 4-3
                // specifically are also the "Saint" milestone (SequenceLevel#milestone). Both
                // are derived automatically - nothing extra needs to be declared here for it.
                .sequence(4, seq -> seq
                        .title("Landbinder")
                        .description("Saint-tier: capable of binding a small area's geography to their will.")
                        .spiritualityCap(300)
                        .potionRecipe(PotionRecipe.builder("example_seq4_potion")
                                .ingredient("minecraft:nether_star", 1)
                                .ingredient("minecraft:end_crystal", 1)
                                .brewingTime(20 * 60 * 20)
                                .notes("A dangerous brew - a botched attempt can scar the land around the cauldron.")
                                .build())
                        .ability(Ability.passive("example_bound_ground")
                                .name("Bound Ground")
                                .description("Terrain they've claimed quietly resists being altered by others.")
                                .symbolism(THRESHOLD)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.instant("example_redraw_terrain")
                                .name("Redraw Terrain")
                                .description("Reshape a small claimed area to match a sketch drawn moments earlier.")
                                .symbolism(Symbolisms.TRANSFORMATION)
                                .cost(70)
                                .onActivate(ctx -> {
                                }))
                        .ability(Ability.channeled("example_dominion_of_maps")
                                .name("Dominion of Maps")
                                .description("Perceive and lightly influence everything happening on a claimed map.")
                                .symbolism(Symbolisms.PERCEPTION, WAYFINDING)
                                .activationCost(50)
                                .upkeepCost(10)
                                .upkeepInterval(20 * 3)
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                .sequence(3, seq -> seq
                        .title("Realm-Walker")
                        .description("Still Saint-tier: can step briefly into the spaces between mapped places.")
                        .spiritualityCap(400)
                        .potionRecipe(PotionRecipe.builder("example_seq3_potion")
                                .ingredient("minecraft:echo_shard", 3)
                                .ingredient("minecraft:recovery_compass", 1)
                                .brewingTime(20 * 60 * 25)
                                .build())
                        .ability(Ability.passive("example_liminal_sense")
                                .name("Liminal Sense")
                                .description("Always aware of the nearest threshold between spaces.")
                                .symbolism(THRESHOLD)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.instant("example_step_between")
                                .name("Step Between")
                                .description("Move directly through the liminal space between two known points.")
                                .symbolism(THRESHOLD, WAYFINDING)
                                .cost(90)
                                .onActivate(ctx -> {
                                }))
                        .ability(Ability.channeled("example_unmapped_refuge")
                                .name("Unmapped Refuge")
                                .description("Open a small pocket space, unreachable unless its location is known.")
                                .symbolism(THRESHOLD)
                                .activationCost(80)
                                .upkeepCost(15)
                                .upkeepInterval(20 * 2)
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                // Sequence 2 and 1 are the "Angel" milestone.
                .sequence(2, seq -> seq
                        .title("Horizon Warden")
                        .description("Angel-tier: watches over everything within the horizon they've charted.")
                        .spiritualityCap(550)
                        .potionRecipe(PotionRecipe.builder("example_seq2_potion")
                                .ingredient("minecraft:nether_star", 2)
                                .ingredient("minecraft:dragon_breath", 1)
                                .brewingTime(20 * 60 * 30)
                                .notes("Extremely dangerous to botch - do not attempt without full Acting.")
                                .build())
                        .ability(Ability.passive("example_horizon_sense")
                                .name("Horizon Sense")
                                .description("Perceive everything happening within their entire charted domain.")
                                .symbolism(Symbolisms.PERCEPTION)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.instant("example_summon_to_map")
                                .name("Summon to Map")
                                .description("Pull a willing target instantly to any point on the charted domain.")
                                .symbolism(WAYFINDING)
                                .cost(150)
                                .onActivate(ctx -> {
                                }))
                        .ability(Ability.channeled("example_wardens_domain")
                                .name("Warden's Domain")
                                .description("Actively enforce the boundaries of the charted domain against intruders.")
                                .symbolism(THRESHOLD, Symbolisms.PERCEPTION)
                                .activationCost(120)
                                .upkeepCost(25)
                                .upkeepInterval(20 * 2)
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                .sequence(1, seq -> seq
                        .title("World-Seam")
                        .description("Still Angel-tier: the lines between mapped places start to answer to them directly.")
                        .spiritualityCap(750)
                        .potionRecipe(PotionRecipe.builder("example_seq1_potion")
                                .ingredient("minecraft:nether_star", 4)
                                .ingredient("minecraft:end_crystal", 2)
                                .brewingTime(20 * 60 * 40)
                                .build())
                        .ability(Ability.passive("example_seamless_awareness")
                                .name("Seamless Awareness")
                                .description("No longer meaningfully distinguishes 'here' from any mapped 'there'.")
                                .symbolism(Symbolisms.PERCEPTION, WAYFINDING)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.instant("example_rewrite_route")
                                .name("Rewrite Route")
                                .description("Force a large-scale, instantaneous change to how two regions connect.")
                                .symbolism(Symbolisms.TRANSFORMATION, THRESHOLD)
                                .cost(250)
                                .onActivate(ctx -> {
                                }))
                        .ability(Ability.channeled("example_seam_walking")
                                .name("Seam-Walking")
                                .description("Exist simultaneously at every threshold within the charted domain.")
                                .symbolism(THRESHOLD)
                                .activationCost(200)
                                .upkeepCost(40)
                                .upkeepInterval(20)
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                // Sequence 0 is the "True God" milestone, and conventionally shares its name
                // with the Pathway itself.
                .sequence(0, seq -> seq
                        .title("The Cartographer")
                        .description("True God: the map and the territory are no longer meaningfully different to them.")
                        .spiritualityCap(1000)
                        .potionRecipe(PotionRecipe.builder("example_seq0_potion")
                                .ingredient("minecraft:nether_star", 8)
                                .ingredient("minecraft:dragon_breath", 4)
                                .ingredient("minecraft:end_crystal", 4)
                                .brewingTime(20 * 60 * 60)
                                .notes("The final brew. TODO: this is the one to design last, once the rest of the Pathway's arc is locked in.")
                                .build())
                        .ability(Ability.passive("example_the_map_is_the_territory")
                                .name("The Map is the Territory")
                                .description("Every place they've ever charted is, in a sense, always within reach.")
                                .symbolism(WAYFINDING, Symbolisms.TRANSFORMATION)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.passive("example_undying_orientation")
                                .name("Undying Orientation")
                                .description("Can never truly be lost, trapped, or bound to a single place again.")
                                .symbolism(Symbolisms.PERCEPTION, THRESHOLD)
                                .onTick(ctx -> {
                                }))
                        .ability(Ability.instant("example_redraw_the_world")
                                .name("Redraw the World")
                                .description("Make a single, permanent change to how a charted region is laid out.")
                                .symbolism(Symbolisms.TRANSFORMATION)
                                .cost(500)
                                .onActivate(ctx -> {
                                }))
                        .ability(Ability.channeled("example_cartographers_dominion")
                                .name("Cartographer's Dominion")
                                .description("Full authority over every charted region at once, for as long as it's sustained.")
                                .symbolism(WAYFINDING, THRESHOLD, Symbolisms.TRANSFORMATION)
                                .activationCost(400)
                                .upkeepCost(80)
                                .upkeepInterval(20)
                                .onStart(ctx -> {
                                })
                                .onUpkeepTick(ctx -> {
                                })
                                .onEnd(ctx -> {
                                })))

                .build();
    }
}
