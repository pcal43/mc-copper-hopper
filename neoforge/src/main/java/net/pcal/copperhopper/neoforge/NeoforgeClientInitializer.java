/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2022-2026 pcal.net
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */

package net.pcal.copperhopper.neoforge;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MinecartRenderer;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.inventory.HopperMenu;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.pcal.copperhopper.common.CohoScreen;

import static net.pcal.copperhopper.common.CohoMod.COHO_MINECART_ENTITY_TYPE_ID;
import static net.pcal.copperhopper.common.CohoMod.COHO_SCREEN_ID;

@EventBusSubscriber(modid = "copperhopper", value = Dist.CLIENT)
public class NeoforgeClientInitializer {

    @SubscribeEvent
    public static void onRegisterClientRegistries(RegisterEvent event) {
        event.register(ClientRegistries.MENU_SCREEN, COHO_SCREEN_ID,
                () -> (MenuScreens.ScreenConstructor<HopperMenu, CohoScreen>) CohoScreen::new);
        event.register(ClientRegistries.ENTITY_RENDERER, COHO_MINECART_ENTITY_TYPE_ID,
                () -> (EntityRendererProvider<AbstractMinecart>) ctx -> new MinecartRenderer(ctx, ModelLayers.HOPPER_MINECART));
    }
}
