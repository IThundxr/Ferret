package dev.ithundxr.ferret.mixin.renderpearl.backend.vulkan;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline.CreateInfo;
import com.mojang.renderpearl.backend.vulkan.VulkanRenderPass;
import dev.ithundxr.ferret.impl.extension.StorageBufferMarker;
import org.lwjgl.vulkan.VK10;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(VulkanRenderPass.class)
public class VulkanRenderPassMixin {
	// Fix the descriptor type for SSBOs
	@Definition(id = "descriptorType", method = "Lorg/lwjgl/vulkan/VkWriteDescriptorSet;descriptorType(I)Lorg/lwjgl/vulkan/VkWriteDescriptorSet;")
	@Expression("?.descriptorType(6)")
	@ModifyArg(method = "pushDescriptors", at = @At("MIXINEXTRAS:EXPRESSION"))
	private int ferret$pushSSBOs(int value, @Local(name = "uniform") CreateInfo.Uniform uniform) {
		if (StorageBufferMarker.isStorageBuffer(uniform)) {
			return VK10.VK_DESCRIPTOR_TYPE_STORAGE_BUFFER;
		} else {
			return value;	
		}
	}
}
