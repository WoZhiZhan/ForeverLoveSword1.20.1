
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.wzz.forever_love_sword.init;

import net.wzz.forever_love_sword.item.*;
import net.wzz.forever_love_sword.ForeverLoveSwordMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

public class ForeverLoveSwordModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, ForeverLoveSwordMod.MODID);
	public static final RegistryObject<Item> FOREVER_LOVE_SWORD = REGISTRY.register("forever_love_sword", () -> new ForeverLoveSwordItem());
	public static final RegistryObject<Item> DEATH = REGISTRY.register("death", () -> new DeathItem());
	public static final RegistryObject<Item> TEST = REGISTRY.register("test_dead", () -> new TestDeadItem());
	public static final RegistryObject<Item> OverrideDEAD = REGISTRY.register("override_dead", () -> new OverrideDeadItem());
	public static final RegistryObject<Item> OverrideDEAD2 = REGISTRY.register("override_dead2", () -> new GLDeadItem());
	public static final RegistryObject<Item> SuperRenderDead = REGISTRY.register("super_render_dead", () -> new SuperRenderDeadItem());
}
