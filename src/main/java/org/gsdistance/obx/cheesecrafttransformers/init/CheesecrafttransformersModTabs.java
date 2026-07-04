/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package org.gsdistance.obx.cheesecrafttransformers.init;

import org.gsdistance.obx.cheesecrafttransformers.CheesecrafttransformersMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

public class CheesecrafttransformersModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CheesecrafttransformersMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CHEESE_CRAFT_TRANSFORMERS = REGISTRY.register("cheese_craft_transformers",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.cheesecrafttransformers.cheese_craft_transformers")).icon(() -> new ItemStack(Items.BLAZE_POWDER)).displayItems((parameters, tabData) -> {
				tabData.accept(CheesecrafttransformersModItems.CTHULUEYE.get());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_DUST.get());
				tabData.accept(CheesecrafttransformersModBlocks.TRANSFORMIUM_BLOCK.get().asItem());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_PICKAXE.get());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_AXE.get());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_SWORD.get());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_SHOVEL.get());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_HOE.get());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_ARMOR_HELMET.get());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_ARMOR_CHESTPLATE.get());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_ARMOR_LEGGINGS.get());
				tabData.accept(CheesecrafttransformersModItems.TRANSFORMIUM_ARMOR_BOOTS.get());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_INGOT.get());
				tabData.accept(CheesecrafttransformersModBlocks.BIO_STEEL_BLOCK.get().asItem());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_PICKAXE.get());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_AXE.get());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_SWORD.get());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_SHOVEL.get());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_HOE.get());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_ARMOR_HELMET.get());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_ARMOR_CHESTPLATE.get());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_ARMOR_LEGGINGS.get());
				tabData.accept(CheesecrafttransformersModItems.BIO_STEEL_ARMOR_BOOTS.get());
				tabData.accept(CheesecrafttransformersModItems.CUCUMBR.get());
				tabData.accept(CheesecrafttransformersModBlocks.CUCUMBER.get().asItem());
				tabData.accept(CheesecrafttransformersModItems.CUCUMBERLANDSCUCUMBERS_SPAWN_EGG.get());
				tabData.accept(CheesecrafttransformersModItems.BIGCUCUMBERBOI_SPAWN_EGG.get());
				tabData.accept(CheesecrafttransformersModItems.BUMBLEBEE_SPAWN_EGG.get());
				tabData.accept(CheesecrafttransformersModItems.CTHULU_SPAWN_EGG.get());
				tabData.accept(CheesecrafttransformersModItems.KEY_OF_THE_SEAS.get());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM.get());
				tabData.accept(CheesecrafttransformersModBlocks.MAGICIUM_BLOCK.get().asItem());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM_PICKAXE.get());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM_AXE.get());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM_SWORD.get());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM_SHOVEL.get());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM_HOE.get());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM_ARMOR_HELMET.get());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM_ARMOR_CHESTPLATE.get());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM_ARMOR_LEGGINGS.get());
				tabData.accept(CheesecrafttransformersModItems.MAGICIUM_ARMOR_BOOTS.get());
				tabData.accept(CheesecrafttransformersModItems.HEART_OF_MAGIC.get());
			}).build());
}