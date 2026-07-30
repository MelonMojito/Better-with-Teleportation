package betterwithteleportation.command;

import betterwithteleportation.config.Data;
import betterwithteleportation.config.Home;
import betterwithteleportation.util.Feedback;
import betterwithteleportation.util.TeleportUtil;
import com.mojang.brigadier.Command;
import net.minecraft.core.net.command.TextFormatting;
import net.minecraft.server.entity.player.PlayerServer;
import org.jetbrains.annotations.NotNull;

public class CommandLogicHome {
	public static int homeTP(PlayerServer sender, Home targetHome){
		Feedback.success(sender, "Teleporting to Home %s", targetHome);
		TeleportUtil.sendToHome(sender, targetHome);
		return Command.SINGLE_SUCCESS;
	}

	public static int homeList(@NotNull PlayerServer sender){
		if (Data.Users.getOrCreate(sender.uuid).homeData.isEmpty()) {
			sender.sendMessage(TextFormatting.GRAY + "< " + TextFormatting.LIGHT_GRAY + "Homes: " + TextFormatting.GRAY + " >");
			sender.sendMessage(TextFormatting.GRAY + "  -No Homes Created-");
			return Command.SINGLE_SUCCESS;
		}
		sender.sendMessage(TextFormatting.GRAY + "< " + TextFormatting.LIGHT_GRAY + "Homes: " + TextFormatting.GRAY + " >");
		for (Home home : Data.Users.getOrCreate(sender.uuid).homeData) {
			sender.sendMessage(TextFormatting.GRAY + "  > " + TextFormatting.LIGHT_GRAY + home.toDescriptiveString());
		}
		sender.sendMessage(TextFormatting.GRAY + "<>");
		return Command.SINGLE_SUCCESS;
	}

	public static int homeDelete(@NotNull PlayerServer sender, Home targetHome){
		Data.Users.getOrCreate(sender.uuid).homeData.remove(targetHome);
		Data.Users.save(sender.uuid);
		Feedback.destructive(sender, "Deleted Home %s", targetHome);
		return Command.SINGLE_SUCCESS;
	}

	public static int homeCreate(@NotNull PlayerServer sender, String name){
		Data.Users.getOrCreate(sender.uuid).homeData.add(new Home(name, sender.x, sender.y, sender.z, sender.dimension));
		Data.Users.save(sender.uuid);
		Feedback.success(sender, "Created Home %s", name);
		return Command.SINGLE_SUCCESS;
	}

	public static int homeRename(@NotNull PlayerServer sender, Home targetHome, String name){
		Data.Users.getOrCreate(sender.uuid).homeData.remove(targetHome);
		String oldName = targetHome.name;
		targetHome.name = name;
		Data.Users.getOrCreate(sender.uuid).homeData.add(targetHome);
		Data.Users.save(sender.uuid);
		Feedback.success(sender, "Renamed Home %s to %s", oldName, name);
		return Command.SINGLE_SUCCESS;
	}
}
