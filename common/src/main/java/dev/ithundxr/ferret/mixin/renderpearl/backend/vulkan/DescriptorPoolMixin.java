package dev.ithundxr.ferret.mixin.renderpearl.backend.vulkan;

import com.mojang.renderpearl.backend.vulkan.DescriptorPool;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VkDescriptorPoolSize;
import org.lwjgl.vulkan.VkDescriptorPoolSize.Buffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(DescriptorPool.class)
public class DescriptorPoolMixin {
	// Add space in the descriptor pool for SSBOs
	@ModifyArg(method = "<init>", at = @At(value = "INVOKE", target = "Lorg/lwjgl/vulkan/VkDescriptorPoolCreateInfo;pPoolSizes(Lorg/lwjgl/vulkan/VkDescriptorPoolSize$Buffer;)Lorg/lwjgl/vulkan/VkDescriptorPoolCreateInfo;"))
	private VkDescriptorPoolSize.Buffer ferret$addSpaceToDescriptorPool(VkDescriptorPoolSize.Buffer sizes) {
		int count = sizes.remaining();

		Buffer withSSBO = VkDescriptorPoolSize.calloc(count + 1, MemoryStack.stackGet());
		for (int i = 0; i < count; i++) {
			withSSBO.get(i).set(sizes.get(i));
		}

		withSSBO.get(count).type(VK10.VK_DESCRIPTOR_TYPE_STORAGE_BUFFER).descriptorCount(4096);
		
		return withSSBO;
	}
}
