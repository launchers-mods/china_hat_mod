package ru.chinahat;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

public class ChinaHatClient implements ClientModInitializer {
    public static boolean hatEnabled = true;
    private static KeyMapping openMenu;

    @Override
    public void onInitializeClient() {
        openMenu = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.chinahat.open_menu",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) {
                client.setScreen(new ChinaHatScreen());
            }
        });
    }

    private static class ChinaHatScreen extends Screen {
        protected ChinaHatScreen() {
            super(Component.literal("China Hat"));
        }

        @Override
        protected void init() {
            int x = this.width / 2 - 100;
            int y = this.height / 2 - 10;
            this.addRenderableWidget(Button.builder(
                Component.literal("Hat: " + (hatEnabled ? "ON" : "OFF")),
                button -> {
                    hatEnabled = !hatEnabled;
                    button.setMessage(Component.literal("Hat: " + (hatEnabled ? "ON" : "OFF")));
                }
            ).bounds(x, y, 200, 20).build());
        }

        @Override
        public boolean isPauseScreen() {
            return false;
        }
    }
}
