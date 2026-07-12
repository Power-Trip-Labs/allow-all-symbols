package powertrip.allow_symbols;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AllowAllSymbols implements ModInitializer {
	public static final String MOD_ID = "allow_symbols";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.warn("Allow all Symbols is my first mod. If you have any issues, please report it in my GitHub.");
		LOGGER.info("Chat symbol restriction disabled!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
