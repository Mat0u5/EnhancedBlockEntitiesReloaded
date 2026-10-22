package foundationgames.enhancedblockentities;

//? if >= 1.20 {

import com.google.auto.service.AutoService;
import net.mat0u5.matlib.services.VersionTrackedMod;

@AutoService(VersionTrackedMod.class)
public class EBEVersionControl implements VersionTrackedMod {

	@Override
	public String modId() {
		return Main.MOD_ID;
	}

	@Override
	public String modReadableName() {
		return Main.MOD_FRIENDLY_NAME;
	}

	@Override
	public String modVersion() {
		return Main.MOD_VERSION;
	}

	@Override
	public String githubRepo() {
		return "Mat0u5/EnhancedBlockEntitiesReloaded";
	}

	@Override
	public boolean checkForUpdates() {
		return false;
	}

	@Override
	public String modrinthUrl() {
		return "https://modrinth.com/mod/ebe-reloaded";
	}

	@Override
	public String discordUrl() {
		return "https://discord.gg/fsRFz9wHjb";
	}
}
//?}
