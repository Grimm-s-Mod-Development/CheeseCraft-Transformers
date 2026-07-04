/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package org.gsdistance.obx.cheesecrafttransformers.init;

import org.gsdistance.obx.cheesecrafttransformers.item.*;
import org.gsdistance.obx.cheesecrafttransformers.CheesecrafttransformersMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import java.util.function.Function;

public class CheesecrafttransformersModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(CheesecrafttransformersMod.MODID);
	public static final DeferredItem<Item> CTHULUEYE;
	public static final DeferredItem<Item> TRANSFORMIUM_DUST;
	public static final DeferredItem<Item> TRANSFORMIUM_BLOCK;
	public static final DeferredItem<Item> TRANSFORMIUM_PICKAXE;
	public static final DeferredItem<Item> TRANSFORMIUM_AXE;
	public static final DeferredItem<Item> TRANSFORMIUM_SWORD;
	public static final DeferredItem<Item> TRANSFORMIUM_SHOVEL;
	public static final DeferredItem<Item> TRANSFORMIUM_HOE;
	public static final DeferredItem<Item> TRANSFORMIUM_ARMOR_HELMET;
	public static final DeferredItem<Item> TRANSFORMIUM_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> TRANSFORMIUM_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> TRANSFORMIUM_ARMOR_BOOTS;
	public static final DeferredItem<Item> BIO_STEEL_INGOT;
	public static final DeferredItem<Item> BIO_STEEL_BLOCK;
	public static final DeferredItem<Item> BIO_STEEL_PICKAXE;
	public static final DeferredItem<Item> BIO_STEEL_AXE;
	public static final DeferredItem<Item> BIO_STEEL_SWORD;
	public static final DeferredItem<Item> BIO_STEEL_SHOVEL;
	public static final DeferredItem<Item> BIO_STEEL_HOE;
	public static final DeferredItem<Item> BIO_STEEL_ARMOR_HELMET;
	public static final DeferredItem<Item> BIO_STEEL_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> BIO_STEEL_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> BIO_STEEL_ARMOR_BOOTS;
	public static final DeferredItem<Item> CUCUMBR;
	public static final DeferredItem<Item> CUCUMBER;
	public static final DeferredItem<Item> CUCUMBERLANDSCUCUMBERS_SPAWN_EGG;
	public static final DeferredItem<Item> BIGCUCUMBERBOI_SPAWN_EGG;
	public static final DeferredItem<Item> BUMBLEBEE_SPAWN_EGG;
	public static final DeferredItem<Item> CTHULU_SPAWN_EGG;
	public static final DeferredItem<Item> KEY_OF_THE_SEAS;
	public static final DeferredItem<Item> MAGICIUM;
	public static final DeferredItem<Item> MAGICIUM_BLOCK;
	public static final DeferredItem<Item> MAGICIUM_PICKAXE;
	public static final DeferredItem<Item> MAGICIUM_AXE;
	public static final DeferredItem<Item> MAGICIUM_SWORD;
	public static final DeferredItem<Item> MAGICIUM_SHOVEL;
	public static final DeferredItem<Item> MAGICIUM_HOE;
	public static final DeferredItem<Item> MAGICIUM_ARMOR_HELMET;
	public static final DeferredItem<Item> MAGICIUM_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> MAGICIUM_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> MAGICIUM_ARMOR_BOOTS;
	public static final DeferredItem<Item> HEART_OF_MAGIC;
	static {
		CTHULUEYE = register("cthulueye", CthulueyeItem::new);
		TRANSFORMIUM_DUST = register("transformium_dust", TransformiumDustItem::new);
		TRANSFORMIUM_BLOCK = block(CheesecrafttransformersModBlocks.TRANSFORMIUM_BLOCK);
		TRANSFORMIUM_PICKAXE = register("transformium_pickaxe", TransformiumPickaxeItem::new);
		TRANSFORMIUM_AXE = register("transformium_axe", TransformiumAxeItem::new);
		TRANSFORMIUM_SWORD = register("transformium_sword", TransformiumSwordItem::new);
		TRANSFORMIUM_SHOVEL = register("transformium_shovel", TransformiumShovelItem::new);
		TRANSFORMIUM_HOE = register("transformium_hoe", TransformiumHoeItem::new);
		TRANSFORMIUM_ARMOR_HELMET = register("transformium_armor_helmet", TransformiumArmorItem.Helmet::new);
		TRANSFORMIUM_ARMOR_CHESTPLATE = register("transformium_armor_chestplate", TransformiumArmorItem.Chestplate::new);
		TRANSFORMIUM_ARMOR_LEGGINGS = register("transformium_armor_leggings", TransformiumArmorItem.Leggings::new);
		TRANSFORMIUM_ARMOR_BOOTS = register("transformium_armor_boots", TransformiumArmorItem.Boots::new);
		BIO_STEEL_INGOT = register("bio_steel_ingot", Bio_SteelIngotItem::new);
		BIO_STEEL_BLOCK = block(CheesecrafttransformersModBlocks.BIO_STEEL_BLOCK);
		BIO_STEEL_PICKAXE = register("bio_steel_pickaxe", Bio_SteelPickaxeItem::new);
		BIO_STEEL_AXE = register("bio_steel_axe", Bio_SteelAxeItem::new);
		BIO_STEEL_SWORD = register("bio_steel_sword", Bio_SteelSwordItem::new);
		BIO_STEEL_SHOVEL = register("bio_steel_shovel", Bio_SteelShovelItem::new);
		BIO_STEEL_HOE = register("bio_steel_hoe", Bio_SteelHoeItem::new);
		BIO_STEEL_ARMOR_HELMET = register("bio_steel_armor_helmet", Bio_SteelArmorItem.Helmet::new);
		BIO_STEEL_ARMOR_CHESTPLATE = register("bio_steel_armor_chestplate", Bio_SteelArmorItem.Chestplate::new);
		BIO_STEEL_ARMOR_LEGGINGS = register("bio_steel_armor_leggings", Bio_SteelArmorItem.Leggings::new);
		BIO_STEEL_ARMOR_BOOTS = register("bio_steel_armor_boots", Bio_SteelArmorItem.Boots::new);
		CUCUMBR = register("cucumbr", CucumbrItem::new);
		CUCUMBER = block(CheesecrafttransformersModBlocks.CUCUMBER);
		CUCUMBERLANDSCUCUMBERS_SPAWN_EGG = register("cucumberlandscucumbers_spawn_egg", properties -> new SpawnEggItem(CheesecrafttransformersModEntities.CUCUMBERLANDSCUCUMBERS.get(), properties));
		BIGCUCUMBERBOI_SPAWN_EGG = register("bigcucumberboi_spawn_egg", properties -> new SpawnEggItem(CheesecrafttransformersModEntities.BIGCUCUMBERBOI.get(), properties));
		BUMBLEBEE_SPAWN_EGG = register("bumblebee_spawn_egg", properties -> new SpawnEggItem(CheesecrafttransformersModEntities.BUMBLEBEE.get(), properties));
		CTHULU_SPAWN_EGG = register("cthulu_spawn_egg", properties -> new SpawnEggItem(CheesecrafttransformersModEntities.CTHULU.get(), properties));
		KEY_OF_THE_SEAS = register("key_of_the_seas", KeyOfTheSeasItem::new);
		MAGICIUM = register("magicium", MagiciumItem::new);
		MAGICIUM_BLOCK = block(CheesecrafttransformersModBlocks.MAGICIUM_BLOCK);
		MAGICIUM_PICKAXE = register("magicium_pickaxe", MagiciumPickaxeItem::new);
		MAGICIUM_AXE = register("magicium_axe", MagiciumAxeItem::new);
		MAGICIUM_SWORD = register("magicium_sword", MagiciumSwordItem::new);
		MAGICIUM_SHOVEL = register("magicium_shovel", MagiciumShovelItem::new);
		MAGICIUM_HOE = register("magicium_hoe", MagiciumHoeItem::new);
		MAGICIUM_ARMOR_HELMET = register("magicium_armor_helmet", MagiciumArmorItem.Helmet::new);
		MAGICIUM_ARMOR_CHESTPLATE = register("magicium_armor_chestplate", MagiciumArmorItem.Chestplate::new);
		MAGICIUM_ARMOR_LEGGINGS = register("magicium_armor_leggings", MagiciumArmorItem.Leggings::new);
		MAGICIUM_ARMOR_BOOTS = register("magicium_armor_boots", MagiciumArmorItem.Boots::new);
		HEART_OF_MAGIC = register("heart_of_magic", HeartOfMagicItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), properties);
	}
}