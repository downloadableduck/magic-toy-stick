package com.jeff.toystick.client;

import com.jeff.toystick.Initializer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class MagicToyStickClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(DummyRenderer.DUMMY_LOCATION, DummyModel::createBodyLayer);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, Initializer.EXPLODING_ENTITY, DummyRenderer::new);
        // This entrypoint is suitable for setting up client-specific logic, such as rendering.
    }
}