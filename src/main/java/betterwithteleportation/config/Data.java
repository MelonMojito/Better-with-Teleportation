package betterwithteleportation.config;

import betterwithteleportation.BetterWithTeleportation;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import melib.config.FileStore;
import melib.config.JsonFile;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Data {

	public static Gson gson = new GsonBuilder()
		.registerTypeAdapter(User.class, new UserJsonAdapter())
		.registerTypeAdapter(Home.class, new HomeJsonAdapter())
		.registerTypeAdapter(Warp.class, new WarpJsonAdapter())
		.setPrettyPrinting().create();

	private static final String configDir = FabricLoader.getInstance().getConfigDir() + "/" + BetterWithTeleportation.MOD_ID;

	public static class Users {

		private static final FileStore<UUID, User> STORE =
			FileStore.byUuid(new File(configDir, "users"), gson, User.class, User::new, user -> user.uuid);

		public static User get(UUID uuid){
			return STORE.get(uuid);
		}
		public static User getOrCreate(UUID uuid){
			return STORE.getOrCreate(uuid);
		}
		public static void save(UUID uuid){
			STORE.save(uuid);
		}
		public static void delete(UUID uuid){
			STORE.delete(uuid);
		}
		public static void reload(){
			STORE.reload();
		}
		public static Map<UUID, User> map(){
			return STORE.map();
		}
	}

	public static class Warps {

		private static final Type warpListType = new TypeToken<List<Warp>>(){}.getType();
		private static final JsonFile<List<Warp>> FILE =
			new JsonFile<>(new File(configDir, "warps.json"), gson, warpListType, ArrayList::new);

		public static List<Warp> warpData(){
			return FILE.get();
		}
		public static void save(){
			FILE.save();
		}
		public static void reload(){
			FILE.reload();
		}
	}
}
