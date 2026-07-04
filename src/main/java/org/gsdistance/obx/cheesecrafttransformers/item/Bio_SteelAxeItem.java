package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class Bio_SteelAxeItem extends AxeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4216, 14f, 0, 56, TagKey.create(Registries.ITEM, ResourceLocation.parse("cheesecrafttransformers:bio_steel_axe_repair_items")));

	public Bio_SteelAxeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 35f, 0f, properties);
	}
}