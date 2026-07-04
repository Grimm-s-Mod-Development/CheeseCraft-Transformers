package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.HoeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class TransformiumHoeItem extends HoeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 16864, 18f, 0, 84, TagKey.create(Registries.ITEM, ResourceLocation.parse("cheesecrafttransformers:transformium_hoe_repair_items")));

	public TransformiumHoeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 5f, 14f, properties);
	}
}