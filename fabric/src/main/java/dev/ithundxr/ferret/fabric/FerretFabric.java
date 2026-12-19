package dev.ithundxr.ferret.fabric;

import dev.ithundxr.ferret.Ferret;
import net.fabricmc.api.ClientModInitializer;

public class FerretFabric implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		Ferret.init();
	}
}
