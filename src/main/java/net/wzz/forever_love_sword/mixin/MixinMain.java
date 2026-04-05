package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

@Mixin(Main.class)
public class MixinMain {

    @Inject(method = "<clinit>", at = @At("HEAD"), cancellable = true)
    private static void clinit(CallbackInfo ci) {
        ci.cancel();
        File file = new File("start_video.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
                BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                writer.write("false");
                writer.close();
            } catch (IOException e) {
                throw new RuntimeException("Error writing to file", e);
            }
        }
    }
}