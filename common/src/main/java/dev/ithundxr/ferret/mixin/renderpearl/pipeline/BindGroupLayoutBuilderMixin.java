package dev.ithundxr.ferret.mixin.renderpearl.pipeline;

import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.Builder;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout.UniformDescription;
import com.mojang.renderpearl.api.pipeline.UniformType;
import dev.ithundxr.ferret.api.extension.pipeline.FerretBindGroupLayoutBuilderExtension;
import dev.ithundxr.ferret.impl.extension.StorageBufferMarker;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

// Adds support for defining SSBOs in BindGroupLayout
@Mixin(BindGroupLayout.Builder.class)
public class BindGroupLayoutBuilderMixin implements FerretBindGroupLayoutBuilderExtension {
	@Shadow
	@Final
	private List<UniformDescription> uniforms;

	@Override
	public Builder ferret$withStorageBuffer(String name) {
		BindGroupLayout.UniformDescription description = new BindGroupLayout.UniformDescription(name, UniformType.UNIFORM_BUFFER);
		((StorageBufferMarker) (Object) description).ferret$markAsStorageBuffer();
		this.uniforms.add(description);
		//noinspection DataFlowIssue
		return (BindGroupLayout.Builder) (Object) this;
	}
}
