package betterwithteleportation.command;

import betterwithteleportation.config.Data;
import betterwithteleportation.config.Warp;
import betterwithteleportation.util.Feedback;
import betterwithteleportation.util.TeleportUtil;
import com.mojang.brigadier.Command;
import net.minecraft.core.net.command.TextFormatting;
import net.minecraft.server.entity.player.PlayerServer;

public class CommandLogicWarp {
	public static int warpTP(PlayerServer sender, Warp targetWarp){
		Feedback.success(sender, "Teleporting to Warp %s", targetWarp);
		TeleportUtil.sendToWarp(sender, targetWarp);
		return Command.SINGLE_SUCCESS;
	}

	public static int warpList(PlayerServer sender){
		if (Data.Warps.warpData.isEmpty()) {
			sender.sendMessage(TextFormatting.GRAY + "< " + TextFormatting.LIGHT_GRAY + "Warps: " + TextFormatting.GRAY + " >");
			sender.sendMessage(TextFormatting.GRAY + "  -No Warps Created-");
			return Command.SINGLE_SUCCESS;
		}
		sender.sendMessage(TextFormatting.GRAY + "< " + TextFormatting.LIGHT_GRAY + "Warps: " + TextFormatting.GRAY + " >");
		for (Warp warp : Data.Warps.warpData) {
			sender.sendMessage(TextFormatting.GRAY + "  > " + TextFormatting.LIGHT_GRAY + warp.toDescriptiveString());
		}
		sender.sendMessage(TextFormatting.GRAY + "<>");
		return Command.SINGLE_SUCCESS;
	}

	public static int warpDelete(PlayerServer sender, Warp targetWarp){
		Data.Warps.warpData.remove(targetWarp);
		Data.Warps.save();
		Feedback.destructive(sender, "Deleted Warp %s", targetWarp);
		return Command.SINGLE_SUCCESS;
	}

	public static int warpCreate(PlayerServer sender, String name){
		Data.Warps.warpData.add(new Warp(name, sender.x, sender.y, sender.z, sender.dimension));
		Data.Warps.save();
		Feedback.success(sender, "Created Warp %s", name);
		return Command.SINGLE_SUCCESS;
	}

	public static int warpRename(PlayerServer sender, Warp targetWarp, String name){
		Data.Warps.warpData.remove(targetWarp);
		String oldName = targetWarp.name;
		targetWarp.name = name;
		Data.Warps.warpData.add(targetWarp);
		Data.Warps.save();
		Feedback.success(sender, "Renamed Warp %s to %s", oldName, name);
		return Command.SINGLE_SUCCESS;
	}
}
