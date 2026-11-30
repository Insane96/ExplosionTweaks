## Upcoming
Requires InsaneLib 2.5.3.1
* Renamed to Explosion Tweaks. Config file and tags now use the new `explosiontweaks` namespace, so existing configs and datapacks need to be moved over
* The config is now a SERVER config (`explosiontweaks/server.toml`) instead of COMMON, so it's decided by the server and synced to clients, and can be overridden per world in `saves/<world>/serverconfig/`
  * **The old `explosiontweaks-common.toml` is no longer read**, copy your changes to `explosiontweaks/server.toml`
* Particle options are back in a client config (`explosiontweaks/client.toml`), so each player can set them
  * Explosions with power 2 or higher show again a cloud of poof and smoke particles, like before 1.15 (can be disabled for low end PCs)
  * The big explosion emitter particle of explosions with power 2 or higher is now hidden by default
* Fixed InsaneSurvivalOverhaul's Mining Charge exploding like TNT instead of digging a tunnel

## 1.0.0.1
* Slightly increased flying block speed 

## 1.0.0.0-alpha
* Initial release  
Missing particle changes