/*
 *	MCreator note:
 *
 *	If you lock base mod element files, you can edit this file and the proxy files
 *	and they won't get overwritten. If you change your mod package or modid, you
 *	need to apply these changes to this file MANUALLY.
 *
 *
 *	If you do not lock base mod element files in Workspace settings, this file
 *	will be REGENERATED on each build.
 *
 */
package net.mcreator.cakeplus;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.mcreator.cakeplus.init.CakeplusModTabs;
import net.mcreator.cakeplus.init.CakeplusModProcedures;
import net.mcreator.cakeplus.init.CakeplusModPaintings;
import net.mcreator.cakeplus.init.CakeplusModItems;
import net.mcreator.cakeplus.init.CakeplusModBlocks;

import net.fabricmc.api.ModInitializer;

public class CakeplusMod implements ModInitializer {
	public static final Logger LOGGER = LogManager.getLogger();
	public static final String MODID = "cakeplus";

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing CakeplusMod");
		CakeplusModTabs.load();

		CakeplusModBlocks.load();
		CakeplusModItems.load();

		CakeplusModPaintings.load();
		CakeplusModProcedures.load();

	}
}
