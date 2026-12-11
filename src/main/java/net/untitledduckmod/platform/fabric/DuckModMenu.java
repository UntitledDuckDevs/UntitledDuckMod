package net.untitledduckmod.platform.fabric;

import net.untitledduckmod.common.helper.Ids;

//? fabric {

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class DuckModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> TinyConfig.getScreen(parent, Ids.MOD_ID);
    }
}
//?}
