package git.artdeell;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Loader-independent constants shared by every build of the mod. */
public final class Aligner {
	public static final String MOD_ID = "aligner";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private Aligner() {}
}
