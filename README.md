# Better with Teleportation

Player teleport requests, personal homes, and server warps for [Better than Adventure](https://betterthanadventure.net/) servers.

Requires [Melib](https://github.com/MelonMojito/Melib).

## Commands

### Teleport requests

| Command             | Description                      |
|---------------------|----------------------------------|
| `/tpa <player>`     | Ask to teleport to a player.     |
| `/tpahere <player>` | Ask a player to teleport to you. |
| `/tpaccept`         | Accept the pending request.      |
| `/tpdeny`           | Deny the pending request.        |

Requests expire after 15 seconds, and cross-dimension teleports are handled automatically.

### Homes (per player)

| Command                      | Description                                     |
|------------------------------|-------------------------------------------------|
| `/home tp <home>`            | Teleport to one of your homes.                  |
| `/home create <name>`        | Save your current position as a home.           |
| `/home rename <home> <name>` | Rename a home.                                  |
| `/home delete <home>`        | Delete a home.                                  |
| `/home list`                 | List your homes with dimension and coordinates. |

### Warps (server-wide)

| Command                      | Description                                    |
|------------------------------|------------------------------------------------|
| `/warp tp <warp>`            | Teleport to a warp.                            |
| `/warp create <name>`        | (Admin) Save your current position as a warp.  |
| `/warp rename <warp> <name>` | (Admin) Rename a warp.                         |
| `/warp delete <warp>`        | (Admin) Delete a warp.                         |
| `/warp list`                 | List all warps with dimension and coordinates. |

## Notes

- Homes are stored per player in `config/betterwithteleportation/users/`; warps are stored server-wide in `config/betterwithteleportation/warps.json`.
- User files from MelonUtilities can be copied into `config/betterwithteleportation/users/` - the home data format is unchanged. Warps previously lived inside MelonUtilities' `config.json` under `warpData`; move that array into `warps.json` to carry them over.
- The mod is server-side; clients do not need it installed.
