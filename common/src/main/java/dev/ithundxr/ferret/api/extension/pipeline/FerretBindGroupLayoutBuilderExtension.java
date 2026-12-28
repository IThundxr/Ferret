package dev.ithundxr.ferret.api.extension.pipeline;

import com.mojang.renderpearl.api.pipeline.BindGroupLayout;

public interface FerretBindGroupLayoutBuilderExtension {
	default BindGroupLayout.Builder ferret$withStorageBuffer(String name) {
		throw new RuntimeException("Implemented with Mixin");
	}
}
