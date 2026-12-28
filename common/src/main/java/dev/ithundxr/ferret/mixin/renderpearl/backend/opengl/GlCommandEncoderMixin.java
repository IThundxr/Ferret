package dev.ithundxr.ferret.mixin.renderpearl.backend.opengl;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.backend.opengl.Uniform;
import com.mojang.renderpearl.backend.opengl.Uniform.Ubo;
import dev.ithundxr.ferret.impl.extension.StorageBufferMarker;
import org.lwjgl.opengl.ARBShaderStorageBufferObject;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(targets = "com.mojang.renderpearl.backend.opengl.GlCommandEncoder")
public class GlCommandEncoderMixin {
	@ModifyArg(
			method = "setupDraw",
			at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL33C;glBindBufferRange(IIIJJ)V"),
			index = 0,
			slice = @Slice(from = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/backend/opengl/GlProgram;getUniform(I)Lcom/mojang/renderpearl/backend/opengl/Uniform;"))
	)
	private int ferret$ssbos(int target, @Local(name = "dirtyUniform") Uniform dirtyUniform) {
		if (dirtyUniform instanceof Ubo && StorageBufferMarker.isStorageBuffer(dirtyUniform)) {
			return ARBShaderStorageBufferObject.GL_SHADER_STORAGE_BUFFER;
		} else {
			return target;
		}
	}
}
