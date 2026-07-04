/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package org.gsdistance.obx.cheesecrafttransformers.init;

import org.gsdistance.obx.cheesecrafttransformers.client.model.Modelyesssss;
import org.gsdistance.obx.cheesecrafttransformers.client.model.ModelCthulu;
import org.gsdistance.obx.cheesecrafttransformers.client.model.ModelBumblebee;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

@EventBusSubscriber(Dist.CLIENT)
public class CheesecrafttransformersModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelyesssss.LAYER_LOCATION, Modelyesssss::createBodyLayer);
		event.registerLayerDefinition(ModelBumblebee.LAYER_LOCATION, ModelBumblebee::createBodyLayer);
		event.registerLayerDefinition(ModelCthulu.LAYER_LOCATION, ModelCthulu::createBodyLayer);
	}
}