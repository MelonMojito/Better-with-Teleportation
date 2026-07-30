package betterwithteleportation.config;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {

	public List<Home> homeData = new ArrayList<>();
	public UUID uuid;

	public User(UUID uuid) {
		this.uuid = uuid;
	}
}
