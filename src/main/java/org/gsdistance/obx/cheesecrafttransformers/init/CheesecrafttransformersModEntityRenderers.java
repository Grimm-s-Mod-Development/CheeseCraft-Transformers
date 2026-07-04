/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package org.gsdistance.obx.cheesecrafttransformers.init;

import org.gsdistance.obx.cheesecrafttransformers.client.renderer.CucumberlandscucumbersRenderer;
import org.gsdistance.obx.cheesecrafttransformers.client.renderer.CthuluRenderer;
import org.gsdistance.obx.cheesecrafttransformers.client.renderer.BumblebeeRenderer;
import org.gsdistance.obx.cheesecrafttransformers.client.renderer.BigcucumberboiRenderer;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

@EventBusSubscriber(Dist.CLIENT)
public class CheesecrafttransformersModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(CheesecrafttransformersModEntities.CUCUMBERLANDSCUCUMBERS.get(), CucumberlandscucumbersRenderer::new);
		event.registerEntityRenderer(CheesecrafttransformersModEntities.BIGCUCUMBERBOI.get(), BigcucumberboiRenderer::new);
		event.registerEntityRenderer(CheesecrafttransformersModEntities.BUMBLEBEE.get(), BumblebeeRenderer::new);
		event.registerEntityRenderer(CheesecrafttransformersModEntities.CTHULU.get(), CthuluRenderer::new);
	}
}