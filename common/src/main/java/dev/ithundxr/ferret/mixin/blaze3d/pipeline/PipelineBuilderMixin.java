package dev.ithundxr.ferret.mixin.blaze3d.pipeline;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.PipelineBuilder;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline.CreateInfo.Uniform;
import com.mojang.renderpearl.api.pipeline.UniformType;
import dev.ithundxr.ferret.impl.extension.StorageBufferMarker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PipelineBuilder.class)
public class PipelineBuilderMixin {
	@ModifyExpressionValue(method = "generateBackendCreateInfo", at = @At(value = "NEW", target = "(Ljava/lang/String;IILcom/mojang/renderpearl/api/pipeline/UniformType;Lcom/mojang/renderpearl/api/GpuFormat;)Lcom/mojang/renderpearl/api/pipeline/CompiledRenderPipeline$CreateInfo$Uniform;"))
	private Uniform ferret$handleShaderStorages(Uniform original, @Local(name = "pipelineUniform") BindGroupLayout.UniformDescription pipelineUniform) {
		if (original.type() == UniformType.UNIFORM_BUFFER && StorageBufferMarker.isStorageBuffer(pipelineUniform)) {
			((StorageBufferMarker) (Object) original).ferret$markAsStorageBuffer();
		}
		return original;
	}
}
