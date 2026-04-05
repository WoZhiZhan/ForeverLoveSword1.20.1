package net.wzz.forever_love_sword.mixin;

import net.minecraft.world.item.UseAnim;
import net.wzz.forever_love_sword.ForeverLoveSwordMod;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Arrays;
import java.util.stream.Stream;

@Mixin(value = UseAnim.class, priority = Integer.MAX_VALUE)
public abstract class MixinUseAnim {
    @Final
    @Mutable
    private static UseAnim[] $VALUES;

    @Invoker(value = "<init>")
    private static UseAnim useAnim$invokeInit(String name, int id) {
        throw new RuntimeException();
    }

    static {
        $VALUES = Stream.concat(Arrays.stream($VALUES), Stream.of(MixinUseAnim.useAnim$invokeInit(
                ForeverLoveSwordMod.MODID + ":BLOCK", $VALUES[$VALUES.length - 1].ordinal() + 1)))
            .toArray(UseAnim[]::new);
    }
}