package betterwithteleportation.config;

import com.google.gson.*;

import java.lang.reflect.Type;
import java.util.UUID;

public class UserJsonAdapter implements JsonDeserializer<User>, JsonSerializer<User> {
	@Override
	public User deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
		JsonObject obj = json.getAsJsonObject();

		JsonObject userDataObj = obj.getAsJsonObject("User Data");
		User user = new User(UUID.fromString(userDataObj.get("userUUID").getAsString()));

		if(obj.has("Home Data")){
			JsonObject homeDataObj = obj.getAsJsonObject("Home Data");
			JsonArray homes = homeDataObj.getAsJsonArray("homes");
			for(JsonElement element : homes){
				user.homeData.add(context.deserialize(element, Home.class));
			}
		}

		return user;
	}

	@Override
	public JsonElement serialize(User src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject obj = new JsonObject();
		JsonObject homeData = new JsonObject();
		JsonObject user = new JsonObject();

		JsonArray homes = new JsonArray();
		for(Home home : src.homeData){
			homes.add(context.serialize(home));
		}
		homeData.add("homes", homes);
		obj.add("Home Data", homeData);

		user.addProperty("userUUID", String.valueOf(src.uuid));
		obj.add("User Data", user);

		return obj;
	}
}
