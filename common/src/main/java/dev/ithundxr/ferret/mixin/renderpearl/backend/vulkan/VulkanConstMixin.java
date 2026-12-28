package dev.ithundxr.ferret.mixin.renderpearl.backend.vulkan;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.renderpearl.backend.vulkan.VulkanConst;
import dev.ithundxr.ferret.api.FerretStorageBufferExtension;
import org.lwjgl.vulkan.VK10;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(VulkanConst.class)
public class VulkanConstMixin {
	// Give any SSBO buffers the shader storage buffer bit
	@ModifyReturnValue(method = "bufferUsageToVk", at = @At("TAIL"))
	private static int ferret$ssboUsageFlag(int original, int usage) {
		if ((usage & FerretStorageBufferExtension.USAGE_SHADER_STORAGE_BUFFER) != 0) {
			original |= VK10.VK_BUFFER_USAGE_STORAGE_BUFFER_BIT;
		}

		return original;
	}
}
