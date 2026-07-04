/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package org.gsdistance.obx.cheesecrafttransformers.init;

import org.gsdistance.obx.cheesecrafttransformers.entity.CucumberlandscucumbersEntity;
import org.gsdistance.obx.cheesecrafttransformers.entity.CthuluEntity;
import org.gsdistance.obx.cheesecrafttransformers.entity.BumblebeeEntity;
import org.gsdistance.obx.cheesecrafttransformers.entity.BigcucumberboiEntity;
import org.gsdistance.obx.cheesecrafttransformers.CheesecrafttransformersMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

@EventBusSubscriber
public class CheesecrafttransformersModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, CheesecrafttransformersMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<CucumberlandscucumbersEntity>> CUCUMBERLANDSCUCUMBERS = register("cucumberlandscucumbers",
			EntityType.Builder.<CucumberlandscucumbersEntity>of(CucumberlandscucumbersEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BigcucumberboiEntity>> BIGCUCUMBERBOI = register("bigcucumberboi",
			EntityType.Builder.<BigcucumberboiEntity>of(BigcucumberboiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(1.8f, 5.4f));
	public static final DeferredHolder<EntityType<?>, EntityType<BumblebeeEntity>> BUMBLEBEE = register("bumblebee",
			EntityType.Builder.<BumblebeeEntity>of(BumblebeeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(80).setUpdateInterval(3)

					.sized(6f, 18f));
	public static final DeferredHolder<EntityType<?>, EntityType<CthuluEntity>> CTHULU = register("cthulu",
			EntityType.Builder.<CthuluEntity>of(CthuluEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(2048).setUpdateInterval(3)

					.sized(60f, 180f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(CheesecrafttransformersMod.MODID, registryname))));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		CucumberlandscucumbersEntity.init(event);
		BigcucumberboiEntity.init(event);
		BumblebeeEntity.init(event);
		CthuluEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(CUCUMBERLANDSCUCUMBERS.get(), CucumberlandscucumbersEntity.createAttributes().build());
		event.put(BIGCUCUMBERBOI.get(), BigcucumberboiEntity.createAttributes().build());
		event.put(BUMBLEBEE.get(), BumblebeeEntity.createAttributes().build());
		event.put(CTHULU.get(), CthuluEntity.createAttributes().build());
	}
}