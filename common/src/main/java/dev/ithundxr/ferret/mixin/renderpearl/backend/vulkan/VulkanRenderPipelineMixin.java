package dev.ithundxr.ferret.mixin.renderpearl.backend.vulkan;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline.CreateInfo;
import com.mojang.renderpearl.backend.vulkan.VulkanRenderPipeline;
import dev.ithundxr.ferret.impl.extension.StorageBufferMarker;
import org.lwjgl.vulkan.VK10;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(VulkanRenderPipeline.class)
public class VulkanRenderPipelineMixin {
	// Fix the descriptor type for SSBOs
	@ModifyArg(method = "compile", at = @At(value = "INVOKE", target = "Lorg/lwjgl/vulkan/VkDescriptorSetLayoutBinding;descriptorType(I)Lorg/lwjgl/vulkan/VkDescriptorSetLayoutBinding;"))
	private static int ferret$handleStorageBuffer(int value, @Local(name = "uniform") CreateInfo.Uniform uniform) {
		if (StorageBufferMarker.isStorageBuffer(uniform)) {
			return VK10.VK_DESCRIPTOR_TYPE_STORAGE_BUFFER;
		} else {
			return value;
		}
	}
}
