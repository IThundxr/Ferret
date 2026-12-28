package dev.ithundxr.ferret.mixin.renderpearl.backend.opengl;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline.CreateInfo;
import com.mojang.renderpearl.backend.opengl.GlProgram;
import com.mojang.renderpearl.backend.opengl.Uniform;
import com.mojang.renderpearl.backend.opengl.Uniform.Ubo;
import dev.ithundxr.ferret.impl.extension.StorageBufferMarker;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.ARBProgramInterfaceQuery;
import org.lwjgl.opengl.ARBShaderStorageBufferObject;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GlProgram.class)
public class GlProgramMixin {
	@Shadow
	@Final
	private int programId;

	@ModifyArg(method = "setupBindGroupLayouts", at = @At(value = "INVOKE", target = "Lit/unimi/dsi/fastutil/ints/Int2ReferenceMap;put(ILjava/lang/Object;)Ljava/lang/Object;"), index = 1)
	private @Nullable Object ferret$handleSSBO(@Nullable Object value, @Local(name = "uniformDescription") CreateInfo.Uniform uniformDescription, @Local(name = "uniformName") String uniformName, @Share("nextSsboBinding") LocalIntRef nextSsboBinding) {
		if (value == null && StorageBufferMarker.isStorageBuffer(uniformDescription)) {
			int index = ARBProgramInterfaceQuery.glGetProgramResourceIndex(this.programId, ARBProgramInterfaceQuery.GL_SHADER_STORAGE_BLOCK, uniformName);
			if (index != -1) {
				int ssboBinding = nextSsboBinding.get();
				nextSsboBinding.set(ssboBinding + 1);

				ARBShaderStorageBufferObject.glShaderStorageBlockBinding(this.programId, index, ssboBinding);
				Ubo ubo = new Uniform.Ubo(ssboBinding);
				((StorageBufferMarker) (Object) ubo).ferret$markAsStorageBuffer();
				return ubo;
			}
		}
		
		return value;
	}
}
