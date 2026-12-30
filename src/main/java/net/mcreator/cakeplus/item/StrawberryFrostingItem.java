
package net.mcreator.cakeplus.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.cakeplus.init.CakeplusModTabs;

public class StrawberryFrostingItem extends Item {
	public StrawberryFrostingItem() {
		super(new Item.Properties().tab(CakeplusModTabs.TAB_CAKE_PLUS).stacksTo(64).rarity(Rarity.COMMON));
	}

	@Override
	public int getUseDuration(ItemStack itemstack) {
		return 0;
	}
}
