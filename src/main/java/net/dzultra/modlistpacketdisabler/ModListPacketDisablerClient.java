package net.dzultra.modlistpacketdisabler;

import net.dzultra.modlistpacketdisabler.config.ModConfig;
import net.dzultra.modlistpacketdisabler.keybinds.KeybindHandler;
import net.dzultra.modlistpacketdisabler.keybinds.ModKeybinds;
import net.fabricmc.api.ClientModInitializer;

public class ModListPacketDisablerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModConfig.HANDLER.load();
        ModKeybinds.register();
        KeybindHandler.register();
    }
}
