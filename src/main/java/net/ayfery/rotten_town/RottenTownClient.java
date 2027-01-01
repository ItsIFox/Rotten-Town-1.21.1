package net.ayfery.rotten_town;

import net.ayfery.rotten_town.entity.RottenEntities;
import net.ayfery.rotten_town.entity.client.deer.DeerModel;
import net.ayfery.rotten_town.entity.client.deer.DeerRenderer;
import net.ayfery.rotten_town.entity.client.starved.StarvedModel;
import net.ayfery.rotten_town.entity.client.starved.StarvedRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class RottenTownClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        EntityModelLayerRegistry.registerModelLayer(StarvedModel.STARVED, StarvedModel::getTexturedModelData);
        EntityRendererRegistry.register(RottenEntities.STARVED, StarvedRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(DeerModel.DEER, DeerModel::getTexturedModelData);
        EntityRendererRegistry.register(RottenEntities.DEER, DeerRenderer::new);
    }
}
