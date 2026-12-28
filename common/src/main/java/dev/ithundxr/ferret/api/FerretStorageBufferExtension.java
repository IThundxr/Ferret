package dev.ithundxr.ferret.api;

import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import dev.ithundxr.ferret.api.extension.pipeline.FerretBindGroupLayoutBuilderExtension;

/// Shader Storage Buffer Objects
///
/// Defined in [BindGroupLayout] with [FerretBindGroupLayoutBuilderExtension#ferret$withStorageBuffer(String)]
///
/// Used with [RenderPass#setUniform(String, GpuBufferSlice)]/[RenderPass#setUniform(String, GpuBuffer)]
/// 
/// Any [GpuBuffer] that is bound as an SSBO must have [FerretStorageBufferExtension#USAGE_SHADER_STORAGE_BUFFER] in its usage flags
public class FerretStorageBufferExtension {
	public static final int USAGE_SHADER_STORAGE_BUFFER = 1 << 30;
}
