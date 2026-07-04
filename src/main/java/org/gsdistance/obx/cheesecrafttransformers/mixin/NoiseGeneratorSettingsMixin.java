package org.gsdistance.obx.cheesecrafttransformers.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import org.gsdistance.obx.cheesecrafttransformers.init.CheesecrafttransformersModBiomes;

import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.Holder;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements CheesecrafttransformersModBiomes.CheesecrafttransformersModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> cheesecrafttransformers_dimensionTypeReference;

	@WrapMethod(method = "surfaceRule")
	public SurfaceRules.RuleSource surfaceRule(Operation<SurfaceRules.RuleSource> original) {
		SurfaceRules.RuleSource retval = original.call();
		if (this.cheesecrafttransformers_dimensionTypeReference != null) {
			retval = CheesecrafttransformersModBiomes.adaptSurfaceRule(retval, this.cheesecrafttransformers_dimensionTypeReference);
		}
		return retval;
	}

	@Override
	public void setcheesecrafttransformersDimensionTypeReference(Holder<DimensionType> dimensionType) {
		this.cheesecrafttransformers_dimensionTypeReference = dimensionType;
	}
}