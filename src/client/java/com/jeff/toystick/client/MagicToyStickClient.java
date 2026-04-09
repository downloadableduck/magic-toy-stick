package com.jeff.toystick.client;

import com.jeff.toystick.Initializer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

public class MagicToyStickClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(DummyRenderer.DUMMY_LOCATION, DummyModel::createBodyLayer);
        EntityRendererRegistry.register(Initializer.EXPLODING_ENTITY, DummyRenderer::new);
        // This entrypoint is suitable for setting up client-specific logic, such as rendering.
    }
}