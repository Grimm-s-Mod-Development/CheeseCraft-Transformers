package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class TransformiumAxeItem extends AxeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 16864, 18f, 0, 84, TagKey.create(Registries.ITEM, ResourceLocation.parse("cheesecrafttransformers:transformium_axe_repair_items")));

	public TransformiumAxeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 53f, 1f, properties);
	}
}