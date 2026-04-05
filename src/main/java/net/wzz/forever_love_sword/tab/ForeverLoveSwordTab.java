package net.wzz.forever_love_sword.tab;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.wzz.forever_love_sword.ForeverLoveSwordMod;
import net.wzz.forever_love_sword.init.ForeverLoveSwordModItems;
import net.wzz.forever_love_sword.util.RainbowText;

public class ForeverLoveSwordTab {
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ForeverLoveSwordMod.MODID);
    public static final RegistryObject<CreativeModeTab> FOREVER = REGISTRY.register("forever",
            () -> CreativeModeTab.builder().title(Component.literal(RainbowText.makeColour("永爱之刃"))).icon(() -> new ItemStack(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get())).displayItems((parameters, tabData) -> {
                        tabData.accept(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get());
                        tabData.accept(ForeverLoveSwordModItems.DEATH.get());
                                tabData.accept(ForeverLoveSwordModItems.TEST.get());
                                tabData.accept(ForeverLoveSwordModItems.OverrideDEAD.get());
                                tabData.accept(ForeverLoveSwordModItems.SuperRenderDead.get());
                                tabData.accept(ForeverLoveSwordModItems.OverrideDEAD2.get());
                    }).withBackgroundLocation(new ResourceLocation("forever_love_sword","textures/tab/tab.png")).withTabsImage(new ResourceLocation("forever_love_sword","textures/071.png")).build());
}
