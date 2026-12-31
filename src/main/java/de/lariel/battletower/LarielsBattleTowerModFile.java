package de.lariel.battletower;

import com.pixelmonmod.pixelmon.Pixelmon;
import com.pixelmonmod.pixelmon.api.config.api.yaml.YamlConfigFactory;
import com.pixelmonmod.pixelmon.api.events.npc.NPCEvent;
import com.pixelmonmod.pixelmon.api.storage.PlayerPartyStorage;
import com.pixelmonmod.pixelmon.api.storage.StorageProxy;
import com.pixelmonmod.pixelmon.battles.controller.participants.BattleParticipant;
import com.pixelmonmod.pixelmon.battles.controller.participants.EntityParticipant;
import com.pixelmonmod.pixelmon.battles.controller.participants.PixelmonWrapper;
import com.pixelmonmod.pixelmon.entities.npcs.NPC;
import de.lariel.battletower.config.LarielsBattleTowerConfig;
import net.minecraft.server.level.ServerPlayer;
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
        Pixelmon.EVENT_BUS.addListener(LarielsBattleTowerModFile::onBattleTowerTrainerBattle);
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

    public static void onBattleTowerTrainerBattle(NPCEvent.StartBattle event) {
        NPC trainer = event.getNPC();
        if (trainer.getCustomName() == null || !trainer.getCustomName().getString().startsWith("BT Ebene ")) {
            return;
        }

        if (!(event.getPlayer() instanceof ServerPlayer player)) {
            return;
        }

        PlayerPartyStorage playerParty = StorageProxy.getPartyNow(player);
        if (playerParty == null || trainer.getParty() == null) {
            LOGGER.warn("Cannot level-scale Battle Tower trainer {} because a party is unavailable.", trainer.getUUID());
            return;
        }

        int battleLevel = Math.max(playerParty.getHighestLevel(), trainer.getParty().getHighestLevel());
        for (BattleParticipant participant : event.getParticipants()) {
            if (!(participant instanceof EntityParticipant trainerParticipant)
                    || participant.getEntity() == null
                    || !participant.getEntity().getUUID().equals(trainer.getUUID())) {
                continue;
            }

            PixelmonWrapper[] battlePokemon = trainerParticipant.allPokemon;
            if (battlePokemon == null || battlePokemon.length == 0) {
                LOGGER.warn("Cannot level-scale Battle Tower trainer {} because its battle party is empty.", trainer.getUUID());
                return;
            }

            for (PixelmonWrapper pokemon : battlePokemon) {
                if (pokemon != null) {
                    pokemon.setTempLevel(battleLevel);
                }
            }
            return;
        }

        LOGGER.warn("Cannot find the battle participant for Battle Tower trainer {}.", trainer.getUUID());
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
