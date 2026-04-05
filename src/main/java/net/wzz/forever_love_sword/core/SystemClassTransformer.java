package net.wzz.forever_love_sword.core;

import com.mojang.logging.LogUtils;
import net.wzz.forever_love_sword.ForeverLoveSwordMod;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

import java.io.File;
import java.lang.instrument.ClassFileTransformer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SystemClassTransformer implements ClassFileTransformer {
    private static final List<Class<?>> allClasses = new CopyOnWriteArrayList<>();

    public static void fieldSnapshot() {
        try {
            for (Class<?> clazz : allClasses) {
                ForeverLoveSwordMod.LOGGER.info("Snapshot Has {}", clazz.getName());
                for (int i = 0; i < clazz.getDeclaredFields().length; i++) {
                    Field field1 = clazz.getDeclaredFields()[i];
                    if (!Modifier.isFinal(field1.getModifiers()) && Modifier.isStatic(field1.getModifiers())
                            && !Modifier.isVolatile(field1.getModifiers())) {
                        field1.setAccessible(true);
                        Object o = field1.get(null);
                        if (o instanceof Boolean) {
                            field1.set(null, false);
                            ForeverLoveSwordMod.LOGGER.info("Snapshot Boolean Field {}", field1.getName());
                        } else if (o instanceof List) {
                            field1.set(null, new ArrayList<>());
                            ForeverLoveSwordMod.LOGGER.info("Snapshot List Field {}", field1.getName());
                        }
                    }
                }
            }
        } catch (Exception ignored) {}
    }

    private LabelNode getLabelNode(final Label label) {
        if (!(label.info instanceof LabelNode)) {
            label.info = new LabelNode();
        }
        return (LabelNode) label.info;
    }

    public static boolean isModClassURL(URL url) {
        if (url == null)
            return false;
        String s = url.getFile();
        if (s.contains("file:"))
            s = s.substring(6);
        if (s.contains("!"))
            s = s.substring(0, s.lastIndexOf("!"));
        File f = new File(s).getParentFile();
        String s2 = ForeverJavaAgent.class.getProtectionDomain().getCodeSource().getLocation().getFile();
        if (s2.contains("file:"))
            s2 = s2.substring(6);
        if (s2.substring(1).equals(s))
            return false;
        return f.getName().equals("mods");
    }

    @Override
    public byte[] transform(ClassLoader loader, String className, Class<?> classBeingRedefined, ProtectionDomain protectionDomain, byte[] classfileBuffer) {
        try {
            String fileName = className.replace('.', '/').concat(".class");
            URL resource = loader.getResource(fileName);
            if (!className.startsWith("net/wzz/forever_love_sword") && isModClassURL(resource)) {
                try {
                    ClassReader classReader = new ClassReader(classfileBuffer);
                    ClassWriter classWriter = new ClassWriter(classReader, -1);
                    ClassNode classNode = new ClassNode(Opcodes.ASM4){
                        @Override
                        public void visitEnd() {
                            if(Modifier.isAbstract(this.access) || Modifier.isInterface(this.access)){
                                return;
                            }
                            for(MethodNode methodNode : this.methods){
                                if(methodNode.name.equals("<init>") || methodNode.name.equals("<clinit>")){
                                    continue;
                                }
                                if(Modifier.isAbstract(methodNode.access)){
                                    continue;
                                }
                                if(Modifier.isNative(methodNode.access)){
                                    continue;
                                }
                                Type type = Type.getReturnType(methodNode.desc);
                                if(type.equals(Type.VOID_TYPE) || type.equals(Type.BOOLEAN_TYPE) || type.getSort() == Type.OBJECT){
                                    InsnList start = new InsnList();
                                    Label returnLable = new Label();
                                    start.add(getLabelNode(new Label()));
                                    start.add(new MethodInsnNode(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "isAllReturn", "()Z"));
                                    start.add(new JumpInsnNode(Opcodes.IFNE, getLabelNode(returnLable)));
                                    methodNode.instructions.insert(start);
                                    InsnList end = new InsnList();
                                    end.add(getLabelNode(returnLable));
                                    if(type.equals(Type.VOID_TYPE)){
                                        end.add(new InsnNode(Opcodes.RETURN));
                                    }
                                    if(type.equals(Type.BOOLEAN_TYPE)){
                                        end.add(new InsnNode(Opcodes.ICONST_0));
                                        end.add(new InsnNode(Opcodes.IRETURN));
                                    }
                                    if(type.getSort() == Type.OBJECT){
                                        end.add(new InsnNode(Opcodes.ACONST_NULL));
                                        end.add(new InsnNode(Opcodes.ARETURN));
                                    }
                                    methodNode.instructions.add(end);
                                    methodNode.maxStack = methodNode.maxStack + 1;
                                }
                            }
                            super.visitEnd();
                        }
                    };
                    classReader.accept(classNode, 0);
                    classNode.accept(classWriter);
                    byte[] b = classWriter.toByteArray();
                    if(b.length > 0){
                        classfileBuffer = b;
                    }
                } catch (Exception ignored) {}
            }
        } catch (Exception ignored) {}
        if ("net/minecraft/world/entity/Entity".equals(className)) {
            ClassReader classReader = new ClassReader(classfileBuffer);
            ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            ClassVisitor classVisitor = new ClassVisitor(Opcodes.ASM7, classWriter) {
                @Override
                public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                    if ("m_146912_".equals(name) || "unsetRemoved".equals(name)) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitVarInsn(Opcodes.ALOAD, 0);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "unsetRemoved", "(Lnet/minecraft/world/entity/Entity;)V", false);
                        mv.visitInsn(Opcodes.RETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitLocalVariable("this", "Lnet/minecraft/world/entity/Entity;", null, start, end, 0);
                        mv.visitMaxs(1, 1);
                        mv.visitEnd();
                        return null;
                    }
                    if ("m_142467_".equals(name) || "setRemoved".equals(name)) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitVarInsn(Opcodes.ALOAD, 0);
                        mv.visitVarInsn(Opcodes.ALOAD, 1);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "setRemoved", "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity$RemovalReason;)V", false);
                        mv.visitInsn(Opcodes.RETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitLocalVariable("this", "Lnet/minecraft/world/entity/Entity;", null, start, end, 0);
                        mv.visitLocalVariable("remove", "Lnet/minecraft/world/entity/Entity$RemovalReason;", null, start, end, 1);
                        mv.visitMaxs(2, 2);
                        mv.visitEnd();
                        return null;
                    }
                    if ("m_146870_".equals(name) || "discard".equals(name)) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitVarInsn(Opcodes.ALOAD, 0);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "discard", "(Lnet/minecraft/world/entity/Entity;)V", false);
                        mv.visitInsn(Opcodes.RETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitLocalVariable("this", "Lnet/minecraft/world/entity/Entity;", null, start, end, 0);
                        mv.visitMaxs(1, 1);
                        mv.visitEnd();
                        return null;
                    }
                    if ("m_142687_".equals(name) || "remove".equals(name)) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitVarInsn(Opcodes.ALOAD, 0);
                        mv.visitVarInsn(Opcodes.ALOAD, 1);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "remove", "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity$RemovalReason;)V", false);
                        mv.visitInsn(Opcodes.RETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitLocalVariable("this", "Lnet/minecraft/world/entity/Entity;", null, start, end, 0);
                        mv.visitLocalVariable("remove", "Lnet/minecraft/world/entity/Entity$RemovalReason;", null, start, end, 1);
                        mv.visitMaxs(2, 2);
                        mv.visitEnd();
                        return null;
                    }
                    if ("onRemovedFromWorld".equals(name)) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitVarInsn(Opcodes.ALOAD, 0);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "onRemovedFromWorld", "(Lnet/minecraft/world/entity/Entity;)V", false);
                        mv.visitInsn(Opcodes.RETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitLocalVariable("this", "Lnet/minecraft/world/entity/Entity;", null, start, end, 0);
                        mv.visitMaxs(1, 1);
                        mv.visitEnd();
                        return null;
                    }
                    return super.visitMethod(access, name, descriptor, signature, exceptions);
                }
            };
            classReader.accept(classVisitor, ClassReader.SKIP_DEBUG);
            return classWriter.toByteArray();
        }
        if ("net/minecraft/client/Minecraft".equals(className)) {
            ClassReader classReader = new ClassReader(classfileBuffer);
            ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            ClassVisitor classVisitor = new ClassVisitor(Opcodes.ASM7, classWriter) {
                @Override
                public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                    if ("m_91152_".equals(name) || "setScreen".equals(name)) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitVarInsn(Opcodes.ALOAD, 0);
                        mv.visitVarInsn(Opcodes.ALOAD, 1);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "setScreen", "(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;)V", false);
                        mv.visitInsn(Opcodes.RETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitLocalVariable("this", "Lnet/minecraft/client/Minecraft;", null, start, end, 0);
                        mv.visitLocalVariable("screen", "Lnet/minecraft/client/gui/screens/Screen;", null, start, end, 1);
                        mv.visitMaxs(2, 2);
                        mv.visitEnd();
                        return null;
                    }
                    return super.visitMethod(access, name, descriptor, signature, exceptions);
                }
            };
            classReader.accept(classVisitor, ClassReader.SKIP_DEBUG);
            return classWriter.toByteArray();
        }
//            if ("net/minecraft/client/multiplayer/ClientLevel".equals(className)) {
//                ClassReader classReader = new ClassReader(classfileBuffer);
//                ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
//                ClassVisitor classVisitor = new ClassVisitor(Opcodes.ASM7, classWriter) {
//                    @Override
//                    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
//                        if ("m_104735_".equals(name) || "entitiesForRendering".equals(name)) {
//                            MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
//                            mv.visitCode();
//                            Label start = new Label();
//                            mv.visitLabel(start);
//                            mv.visitVarInsn(Opcodes.ALOAD, 0);
//                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "entitiesForRendering", "(Lnet/minecraft/client/multiplayer/ClientLevel;)Ljava/lang/Iterable;", false);
//                            mv.visitInsn(Opcodes.ARETURN);
//                            Label end = new Label();
//                            mv.visitLabel(end);
//                            mv.visitLocalVariable("this", "Lnet/minecraft/client/multiplayer/ClientLevel;", null, start, end, 0);
//                            mv.visitMaxs(1, 1);
//                            mv.visitEnd();
//                            return null;
//                        }
//                        return super.visitMethod(access, name, descriptor, signature, exceptions);
//                    }
//                };
//                classReader.accept(classVisitor, ClassReader.SKIP_DEBUG);
//                return classWriter.toByteArray();
//            }
        if ("net/minecraft/world/item/ItemStack".equals(className)) {
            ClassReader classReader = new ClassReader(classfileBuffer);
            ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            ClassVisitor classVisitor = new ClassVisitor(Opcodes.ASM7, classWriter) {
                @Override
                public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                    if ("m_5551_".equals(name) || "releaseUsing".equals(name)) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitVarInsn(Opcodes.ALOAD, 0);
                        mv.visitVarInsn(Opcodes.ALOAD, 1);
                        mv.visitVarInsn(Opcodes.ALOAD, 2);
                        mv.visitVarInsn(Opcodes.ILOAD, 3);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "releaseUsing",
                                "(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;I)V", false);
                        mv.visitInsn(Opcodes.RETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitLocalVariable("this", "Lnet/minecraft/world/item/ItemStack;", null, start, end, 0);
                        mv.visitLocalVariable("world", "Lnet/minecraft/world/level/Level;", null, start, end, 1);
                        mv.visitLocalVariable("entity", "Lnet/minecraft/world/entity/LivingEntity;", null, start, end, 2);
                        mv.visitLocalVariable("i", "I", null, start, end, 3);
                        mv.visitMaxs(4, 4);
                        mv.visitEnd();
                        return null;
                    }
                    return super.visitMethod(access, name, descriptor, signature, exceptions);
                }
            };
            classReader.accept(classVisitor, ClassReader.SKIP_DEBUG);
            return classWriter.toByteArray();
        }
//            if ("net/minecraft/world/level/entity/PersistentEntitySectionManager".equals(className)) {
//                ClassReader classReader = new ClassReader(classfileBuffer);
//                ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
//                ClassVisitor classVisitor = new ClassVisitor(Opcodes.ASM7, classWriter) {
//                    @Override
//                    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
//                        if ("m_157557_".equals(name) || "addEntityUuid".equals(name)) {
//                            MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
//                            mv.visitCode();
//                            Label start = new Label();
//                            mv.visitLabel(start);
//                            mv.visitVarInsn(Opcodes.ALOAD, 0);
//                            mv.visitVarInsn(Opcodes.ALOAD, 1);
//                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "addEntityUuid",
//                                    "(Lnet/minecraft/world/level/entity/PersistentEntitySectionManager;Lnet/minecraft/world/level/entity/EntityAccess;)Z", false);
//                            mv.visitInsn(Opcodes.IRETURN);
//                            Label end = new Label();
//                            mv.visitLabel(end);
//                            mv.visitLocalVariable("this", "Lnet/minecraft/world/level/entity/PersistentEntitySectionManager;", null, start, end, 0);
//                            mv.visitLocalVariable("access", "Lnet/minecraft/world/level/entity/EntityAccess;", null, start, end, 1);
//                            mv.visitMaxs(2, 2);
//                            mv.visitEnd();
//                            return null;
//                        }
//                        if ("m_157538_".equals(name) || "addEntity".equals(name)) {
//                            MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
//                            mv.visitCode();
//                            Label start = new Label();
//                            mv.visitLabel(start);
//                            mv.visitVarInsn(Opcodes.ALOAD, 0);
//                            mv.visitVarInsn(Opcodes.ALOAD, 1);
//                            mv.visitVarInsn(Opcodes.ILOAD, 2);
//                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "addEntity",
//                                    "(Lnet/minecraft/world/level/entity/PersistentEntitySectionManager;Lnet/minecraft/world/level/entity/EntityAccess;Z)Z", false);
//                            mv.visitInsn(Opcodes.IRETURN);
//                            Label end = new Label();
//                            mv.visitLabel(end);
//                            mv.visitLocalVariable("this", "Lnet/minecraft/world/level/entity/PersistentEntitySectionManager;", null, start, end, 0);
//                            mv.visitLocalVariable("access", "Lnet/minecraft/world/level/entity/EntityAccess;", null, start, end, 1);
//                            mv.visitLocalVariable("z", "Z", null, start, end, 2);
//                            mv.visitMaxs(3, 3);
//                            mv.visitEnd();
//                            return null;
//                        }
//                        if ("addEntityWithoutEvent".equals(name)) {
//                            MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
//                            mv.visitCode();
//                            Label start = new Label();
//                            mv.visitLabel(start);
//                            mv.visitVarInsn(Opcodes.ALOAD, 0);
//                            mv.visitVarInsn(Opcodes.ALOAD, 1);
//                            mv.visitVarInsn(Opcodes.ILOAD, 2);
//                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "addEntityWithoutEvent",
//                                    "(Lnet/minecraft/world/level/entity/PersistentEntitySectionManager;Lnet/minecraft/world/level/entity/EntityAccess;Z)Z", false);
//                            mv.visitInsn(Opcodes.IRETURN);
//                            Label end = new Label();
//                            mv.visitLabel(end);
//                            mv.visitLocalVariable("this", "Lnet/minecraft/world/level/entity/PersistentEntitySectionManager;", null, start, end, 0);
//                            mv.visitLocalVariable("access", "Lnet/minecraft/world/level/entity/EntityAccess;", null, start, end, 1);
//                            mv.visitLocalVariable("z", "Z", null, start, end, 2);
//                            mv.visitMaxs(3, 3);
//                            mv.visitEnd();
//                            return null;
//                        }
//                        return super.visitMethod(access, name, descriptor, signature, exceptions);
//                    }
//                };
//                classReader.accept(classVisitor, ClassReader.SKIP_DEBUG);
//                return classWriter.toByteArray();
//            }
//            if ("net/minecraft/client/renderer/entity/EntityRenderer".equals(className)) {
//                ClassReader classReader = new ClassReader(classfileBuffer);
//                ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
//                ClassVisitor classVisitor = new ClassVisitor(Opcodes.ASM7, classWriter) {
//                    @Override
//                    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
//                        if ("m_7392_".equals(name) || "render".equals(name)) {
//                            MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
//                            mv.visitCode();
//                            Label start = new Label();
//                            mv.visitLabel(start);
//                            mv.visitVarInsn(Opcodes.ALOAD, 0);
//                            mv.visitVarInsn(Opcodes.ALOAD, 1);
//                            mv.visitVarInsn(Opcodes.FLOAD, 2);
//                            mv.visitVarInsn(Opcodes.FLOAD, 3);
//                            mv.visitVarInsn(Opcodes.ALOAD, 4);
//                            mv.visitVarInsn(Opcodes.ALOAD, 5);
//                            mv.visitVarInsn(Opcodes.ILOAD, 6);
//                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/mc/ForeverEntityRenderer", "render",
//                                    "(Lnet/minecraft/client/renderer/entity/EntityRenderer;Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", false);
//                            mv.visitInsn(Opcodes.RETURN);
//                            Label end = new Label();
//                            mv.visitLabel(end);
//                            mv.visitLocalVariable("this", "Lnet/minecraft/client/renderer/entity/EntityRenderer;", null, start, end, 0);
//                            mv.visitLocalVariable("world", "Lnet/minecraft/world/entity/Entity;", null, start, end, 1);
//                            mv.visitLocalVariable("f1", "F", null, start, end, 2);
//                            mv.visitLocalVariable("f2", "F", null, start, end, 3);
//                            mv.visitLocalVariable("entity", "Lcom/mojang/blaze3d/vertex/PoseStack;", null, start, end, 4);
//                            mv.visitLocalVariable("multi", "Lnet/minecraft/client/renderer/MultiBufferSource;", null, start, end, 5);
//                            mv.visitLocalVariable("i", "I", null, start, end, 6);
//                            mv.visitMaxs(7, 7);
//                            mv.visitEnd();
//                            return null;
//                        }
//                        return super.visitMethod(access, name, descriptor, signature, exceptions);
//                    }
//                };
//                classReader.accept(classVisitor, ClassReader.SKIP_DEBUG);
//                return classWriter.toByteArray();
//            }
//            if ("com/mojang/blaze3d/vertex/PoseStack".equals(className)) {
//                ClassReader classReader = new ClassReader(classfileBuffer);
//                ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
//                ClassVisitor classVisitor = new ClassVisitor(Opcodes.ASM7, classWriter) {
//                    @Override
//                    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
//                        if ("m_252880_".equals(name) || "translate".equals(name)) {
//                            MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
//                            mv.visitCode();
//                            Label start = new Label();
//                            mv.visitLabel(start);
//                            mv.visitVarInsn(Opcodes.ALOAD, 0);
//                            mv.visitVarInsn(Opcodes.FLOAD, 1);
//                            mv.visitVarInsn(Opcodes.FLOAD, 2);
//                            mv.visitVarInsn(Opcodes.FLOAD, 3);
//                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "translate",
//                                    "(Lcom/mojang/blaze3d/vertex/PoseStack;FFF)V", false);
//                            mv.visitInsn(Opcodes.IRETURN);
//                            Label end = new Label();
//                            mv.visitLabel(end);
//                            mv.visitLocalVariable("this", "Lcom/mojang/blaze3d/vertex/PoseStack;", null, start, end, 0);
//                            mv.visitLocalVariable("f1", "F", null, start, end, 1);
//                            mv.visitLocalVariable("f2", "F", null, start, end, 2);
//                            mv.visitLocalVariable("f3", "F", null, start, end, 3);
//                            mv.visitMaxs(4, 4);
//                            mv.visitEnd();
//                            return null;
//                        }
//                        if ("m_85841_".equals(name) || "scale".equals(name)) {
//                            MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
//                            mv.visitCode();
//                            Label start = new Label();
//                            mv.visitLabel(start);
//                            mv.visitVarInsn(Opcodes.ALOAD, 0);
//                            mv.visitVarInsn(Opcodes.FLOAD, 1);
//                            mv.visitVarInsn(Opcodes.FLOAD, 2);
//                            mv.visitVarInsn(Opcodes.FLOAD, 3);
//                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "scale",
//                                    "(Lcom/mojang/blaze3d/vertex/PoseStack;FFF)V", false);
//                            mv.visitInsn(Opcodes.IRETURN);
//                            Label end = new Label();
//                            mv.visitLabel(end);
//                            mv.visitLocalVariable("this", "Lcom/mojang/blaze3d/vertex/PoseStack;", null, start, end, 0);
//                            mv.visitLocalVariable("f1", "F", null, start, end, 1);
//                            mv.visitLocalVariable("f2", "F", null, start, end, 2);
//                            mv.visitLocalVariable("f3", "F", null, start, end, 3);
//                            mv.visitMaxs(4, 4);
//                            mv.visitEnd();
//                            return null;
//                        }
//                        return super.visitMethod(access, name, descriptor, signature, exceptions);
//                    }
//                };
//                classReader.accept(classVisitor, ClassReader.SKIP_DEBUG);
//                return classWriter.toByteArray();
//            }
//            if (!className.startsWith("net/minecraftforge") && !className.startsWith("met/minecraft") && !className.startsWith("net/wzz/forever_love_sword") && !className.startsWith("com/wzz") && className.startsWith("mods/") || className.startsWith("net/mcreator")) {
//                ClassReader classReader = new ClassReader(classfileBuffer);
//                ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
//                ClassVisitor classVisitor = new ClassVisitor(Opcodes.ASM7, classWriter) {
//                    public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] exceptions) {
//                        if (name.equals("visitMethodInsn") || name.equals("visitMethod") || name.contains("Inject") || name.contains("At") || name.contains("Mixin") || name.contains("DraftGL") || (className.contains("spawn")
//                                || className.contains("Update") || className.contains("living") || className.contains("getRidingEntity") || className.contains("postInit") || className.contains("tick") || className.contains("safe") || className.contains("event")
//                                || className.contains("Bad") || className.contains("updateRidden") || className.contains("onUpdate") || name.contains("@Inject") || className.contains("@At") || className.contains("@Mixin"))
//                                && name.startsWith("func_")) {
//                            return null;
//                        }
//                        return super.visitMethod(access, name, desc, signature, exceptions);
//                    }
//                };
//                classReader.accept(classVisitor, 262144);
//                return classWriter.toByteArray();
//            }
        if (!className.startsWith("net/wzz/forever_love_sword")) {
            ClassReader classReader = new ClassReader(classfileBuffer);
            ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            ClassVisitor classVisitor = new ClassVisitor(Opcodes.ASM7, classWriter) {
                @Override
                public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                    if (("m_21223_".equals(name) || "getHealth".equals(name)) && descriptor.equals("()F")) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitVarInsn(Opcodes.ALOAD, 0);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "getHealth",
                                "(Lnet/minecraft/world/entity/LivingEntity;)F", false);
                        mv.visitInsn(Opcodes.FRETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitLocalVariable("this", "Lnet/minecraft/world/entity/LivingEntity;", null, start, end, 0);
                        mv.visitMaxs(1, 1);
                        mv.visitEnd();
                        return null;
                    }
                    if ("m_21153_".equals(name) || "setHealth".equals(name)) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitVarInsn(Opcodes.ALOAD, 0);
                        mv.visitVarInsn(Opcodes.FLOAD, 1);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "setHealth", "(Lnet/minecraft/world/entity/LivingEntity;F)V", false);
                        mv.visitInsn(Opcodes.RETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitLocalVariable("this", "Lnet/minecraft/world/entity/LivingEntity;", null, start, end, 0);
                        mv.visitLocalVariable("f", "F", null, start, end, 1);
                        mv.visitMaxs(2, 2);
                        mv.visitEnd();
                        return null;
                    }
                    if (className.startsWith("java/lang")) {
                        if ("exit".equals(name) && descriptor.equals("(I)V")) {
                            MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                            mv.visitCode();
                            Label start = new Label();
                            mv.visitLabel(start);
                            mv.visitVarInsn(Opcodes.ILOAD, 0);
                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/SystemUtil",
                                    "exit", "(I)V", false);
                            mv.visitInsn(Opcodes.RETURN);
                            Label end = new Label();
                            mv.visitLabel(end);
                            mv.visitLocalVariable("i", "I", null, start, end, 0);
                            mv.visitMaxs(1, 1);
                            mv.visitEnd();
                            return null;
                        }
                    }
                    if (!className.startsWith("net/minecraftforge")) {
                        if ("post".equals(name)) {
                            if (descriptor.equals("(Lnet/minecraftforge/eventbus/api/Event;)Z")) {
                                MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                                mv.visitCode();
                                Label start = new Label();
                                mv.visitLabel(start);
                                mv.visitVarInsn(Opcodes.ALOAD, 0);
                                mv.visitVarInsn(Opcodes.ALOAD, 1);
                                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "post",
                                        "(Lnet/minecraftforge/eventbus/EventBus;Lnet/minecraftforge/eventbus/api/Event;)Z", false);
                                mv.visitInsn(Opcodes.IRETURN);
                                Label end = new Label();
                                mv.visitLabel(end);
                                mv.visitLocalVariable("this", "Lnet/minecraftforge/eventbus/EventBus;", null, start, end, 0);
                                mv.visitLocalVariable("event", "Lnet/minecraftforge/eventbus/api/Event;", null, start, end, 1);
                                mv.visitMaxs(2, 2);
                                mv.visitEnd();
                                return null;
                            }
                            if (descriptor.equals("(Lnet/minecraftforge/eventbus/api/Event;Lnet/minecraftforge/eventbus/api/IEventBusInvokeDispatcher;)Z")) {
                                MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                                mv.visitCode();
                                Label start = new Label();
                                mv.visitLabel(start);
                                mv.visitVarInsn(Opcodes.ALOAD, 0);
                                mv.visitVarInsn(Opcodes.ALOAD, 1);
                                mv.visitVarInsn(Opcodes.ALOAD, 2);
                                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "post",
                                        "(Lnet/minecraftforge/eventbus/EventBus;Lnet/minecraftforge/eventbus/api/Event;Lnet/minecraftforge/eventbus/api/IEventBusInvokeDispatcher;)Z", false);
                                mv.visitInsn(Opcodes.IRETURN);
                                Label end = new Label();
                                mv.visitLabel(end);
                                mv.visitLocalVariable("this", "Lnet/minecraftforge/eventbus/EventBus;", null, start, end, 0);
                                mv.visitLocalVariable("event", "Lnet/minecraftforge/eventbus/api/Event;", null, start, end, 1);
                                mv.visitLocalVariable("event2", "Lnet/minecraftforge/eventbus/api/IEventBusInvokeDispatcher;", null, start, end, 2);
                                mv.visitMaxs(3, 3);
                                mv.visitEnd();
                                return null;
                            }
                        }
                    }
                    if (!className.startsWith("net/minecraft") && !className.startsWith("jdk")) {
                        if ("fillGradient".contains(name)) {
                            MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                            mv.visitCode();
                            // 插入对现有方法的调用
                            ForeverLoveSwordMod.LOGGER.info("return class " + className + " name " + name);
                            mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "methodReturn", "()Z", false);
                            // 这里根据methodReturn的返回值进行处理（假设它返回一个boolean）
                            Label trueLabel = new Label();
                            Label falseLabel = new Label();
                            // 假设我们要根据 methodReturn 的返回值决定程序的走向
                            mv.visitJumpInsn(Opcodes.IFEQ, falseLabel); // 如果返回值为false, 跳到 falseLabel
                            // 处理返回值为 true 的情况
                            // 可以在这里继续插入代码
                            mv.visitJumpInsn(Opcodes.GOTO, trueLabel); // 跳到 trueLabel
                            // falseLabel 标签
                            mv.visitLabel(falseLabel);
                            // 处理返回值为 false 的情况
                            // 例如返回 null 或者其他逻辑
                            mv.visitLabel(trueLabel);
                            // 继续 method 的逻辑实现
                        }
                    }
                    if (("disableGLRendering".equals(name) || "createOpenGLContext".equals(name)) && descriptor.equals("()V")) {
                        MethodVisitor mv = this.cv.visitMethod(access, name, descriptor, signature, exceptions);
                        mv.visitCode();
                        Label start = new Label();
                        mv.visitLabel(start);
                        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "net/wzz/forever_love_sword/core/EventUtil", "empty",
                                "()V", false);
                        mv.visitInsn(Opcodes.RETURN);
                        Label end = new Label();
                        mv.visitLabel(end);
                        mv.visitMaxs(0, 0);
                        mv.visitEnd();
                        return null;
                    }
                    return super.visitMethod(access, name, descriptor, signature, exceptions);
                }

                @Override
                public void visit(int version, int access, String name, String signature, String superName, String[] interfaces) {
                    super.visit(version, access, name, signature, superName, interfaces);
                    if (shouldTrack(classBeingRedefined)) {
                        allClasses.add(classBeingRedefined);
                        LogUtils.getLogger().info("Add Class And Field {}", classBeingRedefined.getName());
                    }
                }
            };
            ClassNode node = new ClassNode(327680) {
                @Override
                public AnnotationVisitor visitAnnotation(String desc, boolean visible) {
                    if (desc.contains("Lorg/spongepowered/asm/mixin/")) {
                        return null;
                    }
                    return super.visitAnnotation(desc, visible);
                }
            };
            classReader.accept(node, 262144);
            classReader.accept(classVisitor, ClassReader.SKIP_DEBUG);
            return classWriter.toByteArray();
        }
//            if (className.startsWith("armed/Mixins")) {
//                ClassReader classReader = new ClassReader(classfileBuffer);
//                ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
//                ClassNode node = new ClassNode(327680) {
//                    @Override
//                    public AnnotationVisitor visitAnnotation(String desc, boolean visible) {
//                        if (desc.contains("Lorg/spongepowered/asm/mixin/")) {
//                            desc.replace("Mixin", "sb");
//                            return null;
//                        }
//                        return super.visitAnnotation(desc, visible);
//                    }
//                };
//                classReader.accept(node, 262144);
//                return classWriter.toByteArray();
//            }
        return classfileBuffer;
    }

    private static boolean shouldTrack(Class<?> clazz) {
        return ClassUtil.isModClass(clazz) && !clazz.getName().startsWith("net.wzz.forever_love_sword") && !clazz.getName().startsWith("net/minecraftforge")
                && !clazz.getName().startsWith("net/wzz/forever_love_sword") && !clazz.getName().startsWith("net.minecraftforge");
    }
}
