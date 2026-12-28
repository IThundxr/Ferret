package dev.ithundxr.ferret;

import net.minecraft.SharedConstants;
import net.minecraft.util.DevUtil;

public class Ferret {
	public static final String MOD_ID = "ferret";
	
	public static void init() {
		DevUtil.IS_RUNNING_IN_IDE = true;
		SharedConstants.IS_RENDERDOC_ATTACHED = true;
	}
}
