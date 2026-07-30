package betterwithteleportation;

import betterwithteleportation.command.CommandHome;
import betterwithteleportation.command.CommandTPA;
import betterwithteleportation.command.CommandTPAHere;
import betterwithteleportation.command.CommandTPAccept;
import betterwithteleportation.command.CommandTPDeny;
import betterwithteleportation.command.CommandWarp;
import betterwithteleportation.config.Data;
import melib.MelibCommands;
import melib.MelibServer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.net.command.CommandManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import turniplabs.halplibe.HalpLibe;

public class BetterWithTeleportation implements ModInitializer {

	public static final String MOD_ID = HalpLibe.registerMod("betterwithteleportation", true);
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final boolean isServer = FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER;

	@Override
	public void onInitialize() {
		LOGGER.info("Better with Teleportation initializing!");
		Data.Users.reload();
		Data.Warps.reload();
		MelibCommands.onServerRegister(BetterWithTeleportation::registerServerCommands);
		MelibServer.onStarted(BetterWithTeleportation::afterServerStart);
		MelibServer.onTick(TpaManager::tick);
		LOGGER.info("Better with Teleportation initialized!");
	}

	public static void registerServerCommands() {
		CommandManager.registerCommand(new CommandTPA());
		CommandManager.registerCommand(new CommandTPAHere());
		CommandManager.registerCommand(new CommandTPAccept());
		CommandManager.registerCommand(new CommandTPDeny());
		CommandManager.registerCommand(new CommandHome());
		CommandManager.registerCommand(new CommandWarp());
	}

	public static void afterServerStart() {
		if (isServer) {
			Data.Users.reload();
			Data.Warps.reload();
		}
	}
}
