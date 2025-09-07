package net.rj;

import net.fabricmc.api.ModInitializer;
import net.rj.block.RjBlocks;
import net.rj.item.RjItems;
import net.rj.block.RjBlocks;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RjsClimbingMod implements ModInitializer {
	public static final String MOD_ID = "rj";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);



	@Override
	public void onInitialize() {
        RjBlocks.registerModBlocks();

		LOGGER.info("Hello Fabric world!");
	}
}