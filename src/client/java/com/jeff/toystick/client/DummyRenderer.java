package com.jeff.toystick.client;

import com.jeff.toystick.DummyExplodingEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.state.SlimeRenderState;
import net.minecraft.resources.Identifier;

import static com.jeff.toystick.Initializer.MOD_ID;

public class DummyRenderer extends EntityRenderer<DummyExplodingEntity, LivingEntityRenderState> {

    public static final ModelLayerLocation DUMMY_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "dummy"), "main");

    public DummyRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new SlimeRenderState();
    }
}
