package com.dovhal.hideoffhand;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.ChatComponentText;

import org.lwjgl.input.Keyboard;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;

@Mod(
    modid = "hideoffhand",
    name = "Hide Offhand",
    version = "1.0",
    acceptableRemoteVersions = "*",
    dependencies = "required-after:backhand")
public class HideOffhandMod {

    public static boolean hideOffhand = false;
    public static KeyBinding toggleKey;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        toggleKey = new KeyBinding("Toggle Offhand Visibility", Keyboard.KEY_H, "key.categories.gameplay");
        ClientRegistry.registerKeyBinding(toggleKey);
        FMLCommonHandler.instance()
            .bus()
            .register(this);
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.currentScreen == null && toggleKey.isPressed()) {
            hideOffhand = !hideOffhand;
            if (mc.thePlayer != null) {
                mc.thePlayer.addChatMessage(
                    new ChatComponentText("§7[Offhand] §fDisplay: " + (hideOffhand ? "§cHIDDEN" : "§aVISIBLE")));
            }
        }
    }
}
