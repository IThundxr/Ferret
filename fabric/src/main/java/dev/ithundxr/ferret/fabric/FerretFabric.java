package dev.ithundxr.ferret.fabric;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import dev.ithundxr.ferret.Ferret;
import dev.ithundxr.ferret.api.FerretStorageBufferExtension;
import dev.ithundxr.ferret.test.FerretRenderPipelines;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

public class FerretFabric implements ClientModInitializer {
	private static ByteBuffer COLOR_DATA;
	private static GpuBuffer COLOR_SSBO;
	
	@Override
	public void onInitializeClient() {
		Ferret.init();

		LevelRenderEvents.END_MAIN.register(ctx -> {
			if (COLOR_DATA == null) {
				COLOR_DATA = MemoryUtil.memAlloc(16)
						.putFloat(1f)
						.putFloat(0f)
						.putFloat(1f)
						.putFloat(1f)
						.flip();
			}
			
			if (COLOR_SSBO == null) {
				COLOR_SSBO = RenderSystem.getDevice().createBuffer(
						() -> "Ferret SSBO",
						FerretStorageBufferExtension.USAGE_SHADER_STORAGE_BUFFER,
						COLOR_DATA
				);
			}
			
			RenderPass renderPass = ctx.renderPass();

			CompiledRenderPipeline pipeline = RenderSystem.getCompiledPipeline(FerretRenderPipelines.TEST_PIPELINE, renderPass.activeSubpass());
			renderPass.setPipeline(pipeline);

			renderPass.setUniform("TestColor", COLOR_SSBO);
			renderPass.draw(3, 1, 0, 0);
		});
	}
}
