package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.HoeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class Bio_SteelHoeItem extends HoeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4216, 14f, 0, 56, TagKey.create(Registries.ITEM, ResourceLocation.parse("cheesecrafttransformers:bio_steel_hoe_repair_items")));

	public Bio_SteelHoeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 3f, 8f, properties);
	}
}