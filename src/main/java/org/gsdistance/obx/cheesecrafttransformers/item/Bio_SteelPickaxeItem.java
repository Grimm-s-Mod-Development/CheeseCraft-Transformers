package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class Bio_SteelPickaxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4216, 14f, 0, 56, TagKey.create(Registries.ITEM, ResourceLocation.parse("cheesecrafttransformers:bio_steel_pickaxe_repair_items")));

	public Bio_SteelPickaxeItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 15f, 1f));
	}
}