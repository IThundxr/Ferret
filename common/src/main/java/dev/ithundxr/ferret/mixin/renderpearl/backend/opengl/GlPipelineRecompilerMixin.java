package dev.ithundxr.ferret.mixin.renderpearl.backend.opengl;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.pipeline.SpvModule;
import com.mojang.renderpearl.backend.opengl.GlPipelineRecompiler;
import com.mojang.renderpearl.frontend.shaders.SpvUtil;
import com.mojang.renderpearl.util.ShaderCompileException;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.spvc.Spvc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GlPipelineRecompiler.class)
public class GlPipelineRecompilerMixin {
	// Fix for https://github.com/KhronosGroup/SPIRV-Cross/issues/2742
	// Fixed in SPIRV-Cross in be83a37e5d48d60eef84df4462dd68d87dc46428 however LWJGL doesn't have that commit included yet
	@Inject(method = "decompileShader", at = @At(value = "INVOKE", target = "Lorg/lwjgl/util/spvc/Spvc;spvc_compiler_set_entry_point(JLjava/lang/CharSequence;I)I"))
	private void ferret$fixGlslForSSBO(SpvModule spvModule, CallbackInfoReturnable<String> cir, @Local(name = "compiler") long compiler, @Local(name = "spvcResources") long spvcResources) throws ShaderCompileException {
		try (MemoryStack stack = MemoryStack.stackPush()) {
			PointerBuffer pointerReturnBuffer = stack.callocPointer(1);
			PointerBuffer countPointer = stack.callocPointer(1);
			
			SpvUtil.throwIfError(
					Spvc.spvc_resources_get_resource_list_for_type(spvcResources, Spvc.SPVC_RESOURCE_TYPE_STORAGE_BUFFER, pointerReturnBuffer, countPointer),
					"Couldn't get resource list"
			);
			
			long count = countPointer.get(0);
			if (count > 0) {
				SpvUtil.throwIfError(
						Spvc.spvc_compiler_require_extension(compiler, "GL_ARB_shader_storage_buffer_object"),
						"Couldn't require GL_ARB_shader_storage_buffer_object"
				);
			}
		}
	}
}
