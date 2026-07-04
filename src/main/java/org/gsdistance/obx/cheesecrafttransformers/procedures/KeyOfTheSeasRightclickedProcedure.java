package org.gsdistance.obx.cheesecrafttransformers.procedures;

import org.gsdistance.obx.cheesecrafttransformers.init.CheesecrafttransformersModItems;
import org.gsdistance.obx.cheesecrafttransformers.init.CheesecrafttransformersModEntities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.ChatFormatting;

public class KeyOfTheSeasRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player) {
			ItemStack _stktoremove = new ItemStack(CheesecrafttransformersModItems.KEY_OF_THE_SEAS.get());
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
		}
		if (world instanceof ServerLevel _level) {
			_level.getServer().getPlayerList().broadcastSystemMessage(
					Component.literal("[REDACTED] will spawn when the user of the key goes in to ocean").withColor(0x330033).withStyle(ChatFormatting.BOLD).withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.UNDERLINE), false);
		}
		if (world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("deep_frozen_ocean")) || world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("lukewarm_ocean"))
				|| world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("deep_cold_ocean")) || world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("frozen_ocean"))
				|| world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("deep_lukewarm_ocean")) || world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("warm_ocean"))
				|| world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("deep_ocean")) || world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("ocean"))
				|| world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("cold_ocean"))) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = CheesecrafttransformersModEntities.CTHULU.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
				}
			}
		}
	}
}