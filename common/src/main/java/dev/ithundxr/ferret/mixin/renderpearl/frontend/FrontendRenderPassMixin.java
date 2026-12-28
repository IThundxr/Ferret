package dev.ithundxr.ferret.mixin.renderpearl.frontend;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline.CreateInfo;
import com.mojang.renderpearl.frontend.FrontendRenderPass;
import dev.ithundxr.ferret.api.FerretStorageBufferExtension;
import dev.ithundxr.ferret.impl.extension.StorageBufferMarker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FrontendRenderPass.class)
public class FrontendRenderPassMixin {
	@Definition(id = "usage", method = "Lcom/mojang/renderpearl/api/buffers/GpuBuffer;usage()I")
	@Expression("(?.usage()) & 128")
	@ModifyExpressionValue(method = "validateDraw", at = @At("MIXINEXTRAS:EXPRESSION"))
	private int ferret$handleStorageBuffers(int original, @Local(name = "uniform") CreateInfo.Uniform uniform, @Local(name = "valueSlice") GpuBufferSlice valueSlice) {
		if (StorageBufferMarker.isStorageBuffer(uniform)) {
			if ((valueSlice.buffer().usage() & FerretStorageBufferExtension.USAGE_SHADER_STORAGE_BUFFER) == 0) {
				throw new IllegalStateException("Shader storage buffer object " + uniform.name() + " must have FerretStorageBufferExtension.USAGE_SHADER_STORAGE_BUFFER");
			}
			
			return original | GpuBuffer.USAGE_UNIFORM;
		} else {
			return original;
		}
	}
}
