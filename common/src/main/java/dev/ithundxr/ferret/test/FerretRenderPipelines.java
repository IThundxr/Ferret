package dev.ithundxr.ferret.test;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import dev.ithundxr.ferret.Ferret;
import net.minecraft.resources.Identifier;

public class FerretRenderPipelines {
	public static final RenderPipeline TEST_PIPELINE = RenderPipeline.builder()
			.withLocation(Identifier.fromNamespaceAndPath(Ferret.MOD_ID, "test"))
			.withVertexShader(Identifier.fromNamespaceAndPath(Ferret.MOD_ID, "test"))
			.withFragmentShader(Identifier.fromNamespaceAndPath(Ferret.MOD_ID, "test"))
			.withBindGroupLayout(FerretBindGroupLayouts.TEST_LAYOUT)
			.withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
			.withDepthStencilState(DepthStencilState.DEFAULT)
			.withColorTargetState(ColorTargetState.DEFAULT)
			.build();
}
