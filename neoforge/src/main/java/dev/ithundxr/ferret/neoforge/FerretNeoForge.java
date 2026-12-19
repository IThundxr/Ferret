package dev.ithundxr.ferret.neoforge;

import dev.ithundxr.ferret.Ferret;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = Ferret.MOD_ID, dist = Dist.CLIENT)
public class FerretNeoForge {
	public FerretNeoForge() {
		Ferret.init();
	}
}
