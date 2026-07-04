package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class Bio_SteelSwordItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4216, 14f, 0, 56, TagKey.create(Registries.ITEM, ResourceLocation.parse("cheesecrafttransformers:bio_steel_sword_repair_items")));

	public Bio_SteelSwordItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 23f, 2f));
	}
}