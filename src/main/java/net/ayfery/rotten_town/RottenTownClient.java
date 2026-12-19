package net.ayfery.rotten_town;

import net.ayfery.rotten_town.entity.RottenEntites;
import net.ayfery.rotten_town.entity.client.StarvedModel;
import net.ayfery.rotten_town.entity.client.StarvedRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;

public class RottenTownClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        EntityModelLayerRegistry.registerModelLayer(StarvedModel.STARVED, StarvedModel::getTexturedModelData);
        EntityRendererRegistry.register(RottenEntites.STARVED, StarvedRenderer::new);
    }
}
