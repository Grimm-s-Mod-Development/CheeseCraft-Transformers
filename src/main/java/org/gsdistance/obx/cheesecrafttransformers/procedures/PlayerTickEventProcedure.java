package org.gsdistance.obx.cheesecrafttransformers.procedures;

import org.gsdistance.obx.cheesecrafttransformers.network.CheesecrafttransformersModVariables;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.Nullable;

@EventBusSubscriber
public class PlayerTickEventProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).is(ItemTags.create(ResourceLocation.parse("c:bootbefly")))) {
			{
				CheesecrafttransformersModVariables.PlayerVariables _vars = entity.getData(CheesecrafttransformersModVariables.PLAYER_VARIABLES);
				_vars.trfboot = true;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player) {
				_player.getAbilities().mayfly = true;
				_player.onUpdateAbilities();
			}
		} else {
			if (entity.getData(CheesecrafttransformersModVariables.PLAYER_VARIABLES).trfboot) {
				if (entity instanceof Player _player) {
					_player.getAbilities().mayfly = false;
					_player.onUpdateAbilities();
				}
			}
			{
				CheesecrafttransformersModVariables.PlayerVariables _vars = entity.getData(CheesecrafttransformersModVariables.PLAYER_VARIABLES);
				_vars.trfboot = false;
				_vars.markSyncDirty();
			}
		}
	}
}