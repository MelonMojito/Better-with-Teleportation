package betterwithteleportation.util;

import betterwithteleportation.config.Home;
import betterwithteleportation.config.Warp;
import melib.util.Teleport;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.world.Dimension;

public class TeleportUtil {

	public static void sendToHome(Player player, Home home) {
		Teleport.teleport(home.x, home.y, home.z, player, Dimension.getDimensionList().get(home.dimID));
	}

	public static void sendToWarp(Player player, Warp warp) {
		Teleport.teleport(warp.x, warp.y, warp.z, player, Dimension.getDimensionList().get(warp.dimID));
	}
}
