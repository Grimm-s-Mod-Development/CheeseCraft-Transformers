package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class HeartOfMagicItem extends Item {
	public HeartOfMagicItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE));
	}
}