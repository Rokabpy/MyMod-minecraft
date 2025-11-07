/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.secondl.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.secondl.item.TestItem;
import net.mcreator.secondl.SecondlMod;

public class SecondlModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(SecondlMod.MODID);
	public static final DeferredItem<Item> TEST = REGISTRY.register("test", TestItem::new);
	// Start of user code block custom items
	// End of user code block custom items
}