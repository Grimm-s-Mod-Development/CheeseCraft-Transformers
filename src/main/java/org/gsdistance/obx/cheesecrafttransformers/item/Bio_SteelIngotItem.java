package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class Bio_SteelIngotItem extends Item {
	public Bio_SteelIngotItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC));
	}
}