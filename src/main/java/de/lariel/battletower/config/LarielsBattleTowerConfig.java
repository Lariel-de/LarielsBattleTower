package de.lariel.battletower.config;

import com.pixelmonmod.pixelmon.api.config.api.data.ConfigPath;
import com.pixelmonmod.pixelmon.api.config.api.yaml.AbstractYamlConfig;
import de.lariel.battletower.LarielsBattleTowerModFile;
import info.pixelmon.repack.org.spongepowered.objectmapping.ConfigSerializable;

@SuppressWarnings("FieldCanBeLocal")
@ConfigSerializable
@ConfigPath("config/" + LarielsBattleTowerModFile.MOD_ID + "/config.yml")
public class LarielsBattleTowerConfig extends AbstractYamlConfig {
    public LarielsBattleTowerConfig() {
        super();
    }
}
