package com.example.tomatomod.client;

import com.example.tomatomod.TomatoMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public class TomatoModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(TomatoMod.TOMATO_MONSTER, TomatoMonsterRenderer::new);
        EntityRendererRegistry.register(TomatoMod.TOMATO_PROJECTILE, FlyingItemEntityRenderer::new);
    }
}
