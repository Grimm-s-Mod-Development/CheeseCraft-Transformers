/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package org.gsdistance.obx.cheesecrafttransformers.init;

import org.gsdistance.obx.cheesecrafttransformers.CheesecrafttransformersMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class CheesecrafttransformersModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, CheesecrafttransformersMod.MODID);
	public static final DeferredHolder<SoundEvent, SoundEvent> SIXSEVEN = REGISTRY.register("sixseven", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("cheesecrafttransformers", "sixseven")));
	public static final DeferredHolder<SoundEvent, SoundEvent> WHERUGOIGO = REGISTRY.register("wherugoigo", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("cheesecrafttransformers", "wherugoigo")));
}