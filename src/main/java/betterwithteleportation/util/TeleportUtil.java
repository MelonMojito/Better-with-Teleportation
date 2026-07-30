package betterwithteleportation.util;

import betterwithteleportation.BetterWithTeleportation;
import betterwithteleportation.config.Home;
import betterwithteleportation.config.Warp;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.util.helper.DyeColor;
import net.minecraft.core.world.Dimension;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.entity.player.PlayerServer;
import org.jetbrains.annotations.NotNull;

public class TeleportUtil {

	public static void teleport(double x, double y, double z, @NotNull Player player, @NotNull Dimension dimension){

		player.world.playSoundAtEntity(null, player, "mob.ghast.fireball", 1f, 2f);
		if (BetterWithTeleportation.isServer){
			if(player.dimension != dimension.id){
				MinecraftServer mc = MinecraftServer.getInstance();
				mc.playerList.sendPlayerToOtherDimension((PlayerServer) player, dimension.id, DyeColor.WHITE, false);
			}
			((PlayerServer) player).playerNetServerHandler.teleport(x, y + 0.2, z);
		} else {
			if(player.dimension != dimension.id){
				//client stuff
			}
			player.setPos(x, y + player.bbHeight + 0.2, z);
		}
		player.world.playSoundAtEntity(null, player, "mob.ghast.fireball", 1f, 2f);

	}

	public static void teleport(double x, double y, double z, @NotNull Player player){
		player.world.playSoundAtEntity(null, player, "mob.ghast.fireball", 1f, 2f);
		if (BetterWithTeleportation.isServer){
			((PlayerServer) player).playerNetServerHandler.teleport(x, y + 0.2, z);
		} else {
			player.setPos(x, y + player.bbHeight + 0.2, z);
		}
		player.world.playSoundAtEntity(null, player, "mob.ghast.fireball", 1f, 2f);
	}

	public static void sendToHome(Player player, Home home) {
		teleport(home.x, home.y, home.z, player, Dimension.getDimensionList().get(home.dimID));
	}

	public static void sendToWarp(Player player, Warp warp) {
		teleport(warp.x, warp.y, warp.z, player, Dimension.getDimensionList().get(warp.dimID));
	}
}
