package net.wzz.forever_love_sword.core;

import cpw.mods.modlauncher.api.INameMappingService;
import cpw.mods.modlauncher.serviceapi.ILaunchPluginService;
import net.minecraftforge.fml.loading.FMLLoader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

import java.util.EnumSet;

public class ForeverTransformer implements ILaunchPluginService {
  public String unmap(String name) {
    return FMLLoader.getNameFunction("srg").map(f -> f.apply(INameMappingService.Domain.CLASS, name)).orElse(name);
  }
  
  public String name() {
    return "Forever Launch Plugin Service";
  }
  
  public EnumSet<Phase> handlesClass(Type classType, boolean isEmpty) {
    return EnumSet.of(Phase.BEFORE);
  }
  
  public boolean processClass(Phase phase, ClassNode classNode, Type classType) {
    if (classNode.name.equals("net/minecraft/world/entity/LivingEntity")) {
      for (MethodNode methodNode : classNode.methods) {
        if (methodNode.name.equals("m_21223_") && methodNode.desc.equals("()F")) {
          methodNode.instructions.clear();
          methodNode.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
          methodNode.instructions.add(new MethodInsnNode(
                  Opcodes.INVOKESTATIC,
                  "net/wzz/forever_love_sword/core/EventUtil",
                  "getHealth",
                  "(Lnet/minecraft/world/entity/LivingEntity;)F",
                  false
          ));
          methodNode.instructions.add(new InsnNode(Opcodes.FRETURN));
        }
        if (methodNode.name.equals("m_21153_") && methodNode.desc.equals("(F)V")) {
          methodNode.instructions.clear();
          methodNode.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
          methodNode.instructions.add(new VarInsnNode(Opcodes.FLOAD, 1));
          methodNode.instructions.add(new MethodInsnNode(
                  Opcodes.INVOKESTATIC,
                  "net/wzz/forever_love_sword/core/EventUtil",
                  "setHealth",
                  "(Lnet/minecraft/world/entity/LivingEntity;F)V",
                  false
          ));
          methodNode.instructions.add(new InsnNode(Opcodes.RETURN));
        }
      }
      return true;
    }
    if (classNode.name.equals("net/minecraft/world/entity/Entity")) {
      for (MethodNode methodNode : classNode.methods) {
        if (methodNode.name.equals("m_146912_") && methodNode.desc.equals("()V")) {
          methodNode.instructions.clear();
          methodNode.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
          methodNode.instructions.add(new MethodInsnNode(
                  Opcodes.INVOKESTATIC,
                  "net/wzz/forever_love_sword/core/EventUtil",
                  "unsetRemoved",
                  "(Lnet/minecraft/world/entity/Entity;)V",
                  false
          ));
          methodNode.instructions.add(new InsnNode(Opcodes.RETURN));
        }
      }
      return true;
    }
    return false;
  }
}
