package ru.chinahat;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.glfw.GLFW;

public class ChinaHatClient implements ClientModInitializer {
    public static boolean hatEnabled = true;
    public static final ModelLayerLocation HAT_LAYER =
        new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("chinahat", "china_hat"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(HAT_LAYER, ChinaHatModel::createLayer);

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((entityType, renderer, helper, context) -> {
            if (renderer instanceof AvatarRenderer<?> avatarRenderer) {
                helper.register(new ChinaHatRenderLayer(avatarRenderer, context.getModelSet()));
            }
        });

        KeyMapping openMenu = KeyBindingHelper.registerKeyBinding(new KeyMapping(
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