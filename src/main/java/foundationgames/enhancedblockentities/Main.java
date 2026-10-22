package foundationgames.enhancedblockentities;

//? if >= 1.20 {
import com.google.auto.service.AutoService;
import net.mat0u5.matlib.MatLib;
import net.mat0u5.matlib.services.MultiplatformModInitializer;
//?}
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

//? if < 1.20 {
/*public class Main {
*///?} else {
@AutoService(MultiplatformModInitializer.class)
public class Main implements MultiplatformModInitializer {
//?}

	public static final String MOD_ID = "enhancedblockentities";
	public static final String MOD_VERSION = "0.13.2";
	public static final String MOD_FRIENDLY_NAME = "Enhanced Block Entities Reloaded";
	public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

	//? if < 1.20 {
	/*public static void onInitialize() {
		LOGGER.info("Initializing {}", MOD_ID);
		LOGGER.info("{}: { version: {}; friendly_name: {} }", MOD_ID, MOD_VERSION, MOD_FRIENDLY_NAME);
	}
	*///?} else {
	@Override
	public void onInitialize() {
		LOGGER.info("Initializing {} [{} {}] with MatLib [{}]", MOD_ID, MatLib.platform().loader().name(), MatLib.platform().mcVersion(), MatLib.MOD_VERSION);
		LOGGER.info("{}: { version: {}; friendly_name: {} }", MOD_ID, MOD_VERSION, MOD_FRIENDLY_NAME);
	}
	//?}
}
