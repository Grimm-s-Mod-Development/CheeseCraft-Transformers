/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package org.gsdistance.obx.cheesecrafttransformers.init;

import org.gsdistance.obx.cheesecrafttransformers.block.TransformiumBlockBlock;
import org.gsdistance.obx.cheesecrafttransformers.block.MagiciumBlockBlock;
import org.gsdistance.obx.cheesecrafttransformers.block.CucumberBlock;
import org.gsdistance.obx.cheesecrafttransformers.block.Bio_SteelBlockBlock;
import org.gsdistance.obx.cheesecrafttransformers.CheesecrafttransformersMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

public class CheesecrafttransformersModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(CheesecrafttransformersMod.MODID);
	public static final DeferredBlock<Block> TRANSFORMIUM_BLOCK;
	public static final DeferredBlock<Block> BIO_STEEL_BLOCK;
	public static final DeferredBlock<Block> CUCUMBER;
	public static final DeferredBlock<Block> MAGICIUM_BLOCK;
	static {
		TRANSFORMIUM_BLOCK = register("transformium_block", TransformiumBlockBlock::new);
		BIO_STEEL_BLOCK = register("bio_steel_block", Bio_SteelBlockBlock::new);
		CUCUMBER = register("cucumber", CucumberBlock::new);
		MAGICIUM_BLOCK = register("magicium_block", MagiciumBlockBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class BlocksClientSideHandler {
		@SubscribeEvent
		public static void blockColorLoad(RegisterColorHandlersEvent.Block event) {
			CucumberBlock.blockColorLoad(event);
		}
	}
}