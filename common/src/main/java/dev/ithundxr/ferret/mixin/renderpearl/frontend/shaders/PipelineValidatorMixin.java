package dev.ithundxr.ferret.mixin.renderpearl.frontend.shaders;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline.CreateInfo;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.frontend.shaders.PipelineValidator;
import dev.ithundxr.ferret.impl.extension.StorageBufferMarker;
import org.lwjgl.util.spvc.Spvc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PipelineValidator.class)
public class PipelineValidatorMixin {
	// Fix the resource type for SSBOs
	@WrapOperation(method = "validatePipelineCreateInfo", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/frontend/shaders/SpvUtil;resourceType(Lcom/mojang/renderpearl/api/pipeline/UniformType;)I"))
	private static int ferret$handleStorageBuffer(UniformType uniformType, Operation<Integer> original, @Local(name = "pipelineUniform") CreateInfo.Uniform pipelineUniform) {
		if (uniformType == UniformType.UNIFORM_BUFFER && StorageBufferMarker.isStorageBuffer(pipelineUniform)) {
			return Spvc.SPVC_RESOURCE_TYPE_STORAGE_BUFFER;
		} else {
			return original.call(uniformType);
		}
	}
}
