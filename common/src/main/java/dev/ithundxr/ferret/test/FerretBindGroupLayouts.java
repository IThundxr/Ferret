package dev.ithundxr.ferret.test;

import com.mojang.renderpearl.api.pipeline.BindGroupLayout;

public class FerretBindGroupLayouts {
	public static final BindGroupLayout TEST_LAYOUT = BindGroupLayout.builder()
			.ferret$withStorageBuffer("TestColor")
			.build();
}
