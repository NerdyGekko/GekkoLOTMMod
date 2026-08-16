package gekko.lotm;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GekkoLotmMod implements ModInitializer {
	public static final String MOD_ID = "gekko-lotm-mod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		gekko.lotm.beyonder.BeyonderAttachments.init();

		// This is how a real Pathway gets registered once it exists - see
		// gekko.lotm.beyonder.example.ExamplePathway for the template to copy from.
		// ExamplePathway itself is never registered; it's a reference only.
		// gekko.lotm.beyonder.PathwayRegistry.register(gekko.lotm.beyonder.example.ExamplePathway.build());
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
