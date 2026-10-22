package foundationgames.enhancedblockentities.platform.fabric;

//? if fabric {

import foundationgames.enhancedblockentities.EBESetup;
import foundationgames.enhancedblockentities.EnhancedBlockEntities;
import net.fabricmc.api.ClientModInitializer;

public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		//? if < 1.20 {
		/*EnhancedBlockEntities.initClient();
		EBESetup.applyRenderLayers();
		EnhancedBlockEntities.registerLoaderEvents();
		*///?}
	}
}
//?}
