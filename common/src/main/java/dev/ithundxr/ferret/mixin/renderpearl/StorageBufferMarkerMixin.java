package dev.ithundxr.ferret.mixin.renderpearl;

import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline.CreateInfo;
import com.mojang.renderpearl.backend.opengl.Uniform;
import dev.ithundxr.ferret.impl.extension.StorageBufferMarker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({BindGroupLayout.UniformDescription.class, CreateInfo.Uniform.class, Uniform.Ubo.class})
public class StorageBufferMarkerMixin implements StorageBufferMarker {
	@Unique
	private boolean ferret$isStorageBuffer;

	@Override
	public boolean ferret$isStorageBuffer() {
		return ferret$isStorageBuffer;
	}

	@Override
	public void ferret$markAsStorageBuffer() {
		ferret$isStorageBuffer = true;
	}
}
