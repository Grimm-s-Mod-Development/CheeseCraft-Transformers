package org.gsdistance.obx.cheesecrafttransformers.item;

import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class CucumbrItem extends Item {
	public CucumbrItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).food((new FoodProperties.Builder()).nutrition(4).saturationModifier(2f).build(), Consumables.defaultFood().animation(ItemUseAnimation.NONE).build()));
	}
}