package insane96mcp.explosiontweaks;

import com.mojang.logging.LogUtils;
import insane96mcp.insanelib.setup.ILModConfig;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(ExplosionTweaks.MOD_ID)
public class ExplosionTweaks {
    public static final String MOD_ID = "explosiontweaks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final String MAIN_MODULE = MOD_ID + ":main";
    public static final String CLIENT_MODULE = MOD_ID + ":client";

    public static ILModConfig CONFIG;
    public static ILModConfig CLIENT_CONFIG;

    public ExplosionTweaks(IEventBus modEventBus, ModContainer modContainer) {
        CONFIG = new ILModConfig(ResourceLocation.parse(MAIN_MODULE), "Single Module", ModConfig.Type.SERVER, modEventBus, ExplosionTweaks.class.getClassLoader());
        modContainer.registerConfig(ModConfig.Type.SERVER, CONFIG.spec, MOD_ID + "/server.toml");
        CLIENT_CONFIG = new ILModConfig(ResourceLocation.parse(CLIENT_MODULE), "Client", ModConfig.Type.CLIENT, modEventBus, ExplosionTweaks.class.getClassLoader());
        modContainer.registerConfig(ModConfig.Type.CLIENT, CLIENT_CONFIG.spec, MOD_ID + "/client.toml");
    }

    public static ResourceLocation location(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
