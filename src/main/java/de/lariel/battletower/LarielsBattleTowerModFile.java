package de.lariel.battletower;

import com.pixelmonmod.pixelmon.api.config.api.yaml.YamlConfigFactory;
import de.lariel.battletower.config.LarielsBattleTowerConfig;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

@Mod(LarielsBattleTowerModFile.MOD_ID)
@EventBusSubscriber(modid = LarielsBattleTowerModFile.MOD_ID)
public class LarielsBattleTowerModFile {

    public static final String MOD_ID = "larielsbattletower";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    private static LarielsBattleTowerModFile instance;

    private LarielsBattleTowerConfig config;

    public LarielsBattleTowerModFile(IEventBus bus) {
        instance = this;

        reloadConfig();

        bus.addListener(LarielsBattleTowerModFile::onModLoad);
    }

    public static void onModLoad(FMLCommonSetupEvent event) {
    }

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        // Logic for when the server is starting here
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
    }

    @SubscribeEvent
    public static void onCommandRegister(RegisterCommandsEvent event) {
    }

    @SubscribeEvent
    public static void onNpcEditorInteract(PlayerInteractEvent.EntityInteractSpecific event) {
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
    }

    @SubscribeEvent
    public static void onServerStopped(ServerStoppedEvent event) {
    }

    public static LarielsBattleTowerModFile getInstance() {
        return instance;
    }

    @SuppressWarnings("unused")
    public static Logger getLogger() {
        return LOGGER;
    }

    public static LarielsBattleTowerConfig getConfig() {
        return instance.config;
    }

    public void reloadConfig() {
        try {
            this.config = YamlConfigFactory.getInstance(LarielsBattleTowerConfig.class);
        } catch (IOException e) {
            LOGGER.error("Failed to load config", e);
        }
    }
}
