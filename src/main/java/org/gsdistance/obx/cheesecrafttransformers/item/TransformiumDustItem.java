package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class TransformiumDustItem extends Item {
	public TransformiumDustItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC));
	}
}