package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class TransformiumSwordItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 16864, 18f, 0, 84, TagKey.create(Registries.ITEM, ResourceLocation.parse("cheesecrafttransformers:transformium_sword_repair_items")));

	public TransformiumSwordItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 37f, 6f));
	}
}