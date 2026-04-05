package net.wzz.forever_love_sword.core;

import cpw.mods.modlauncher.Launcher;
import cpw.mods.modlauncher.ModuleLayerHandler;
import cpw.mods.modlauncher.api.NamedPath;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess;

import java.io.File;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.module.ResolvedModule;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.security.CodeSource;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.SharedConstants;
import net.minecraftforge.fml.loading.ModDirTransformerDiscoverer;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;
import org.jetbrains.annotations.NotNull;
import sun.misc.Unsafe;

public final class ClassUtil {
  public static final Unsafe UNSAFE = getUnsafe();
  private static final MethodHandles.Lookup lookup = (MethodHandles.Lookup)getFieldValue(MethodHandles.Lookup.class, "IMPL_LOOKUP", MethodHandles.Lookup.class);
  private static final Object internalUNSAFE = getInternalUNSAFE();
  private static MethodHandle objectFieldOffsetInternal;

  public ClassUtil() {
  }

  private static Unsafe getUnsafe() {
    try {
      Field theUnsafe = Unsafe.class.getDeclaredField("theUnsafe");
      theUnsafe.setAccessible(true);
      return (Unsafe)theUnsafe.get((Object)null);
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  public static boolean isModClass(Class<?> clazz) {
    CodeSource codeSource = clazz.getProtectionDomain().getCodeSource();
    if (codeSource != null && codeSource.getLocation() != null && !codeSource.getLocation().getFile().isEmpty()) {
      String s = codeSource.getLocation().getFile();
      if (s.contains("!"))
        s = s.substring(0, s.lastIndexOf("!"));
      if (s.contains("file:"))
        s = s.substring(4);
      File f = new File(s);
      return f.getParentFile().getName().equals("mods");
    }
    return false;
  }

  private static Object getInternalUNSAFE() {
    try {
      Class<?> clazz = lookup.findClass("jdk.internal.misc.Unsafe");
      return lookup.findStatic(clazz, "getUnsafe", MethodType.methodType(clazz)).invoke();
    } catch (Throwable e) {
      e.printStackTrace();
      return null;
    }
  }

  public static <T> T getFieldValue(Field f, Object target, Class<T> clazz) {
    try {
      long offset;
      if (Modifier.isStatic(f.getModifiers())) {
        target = UNSAFE.staticFieldBase(f);
        offset = UNSAFE.staticFieldOffset(f);
      } else {
        offset = objectFieldOffset(f);
      }

      return (T)UNSAFE.getObject(target, offset);
    } catch (Throwable e) {
      e.printStackTrace();
      return null;
    }
  }

  public static long objectFieldOffset(Field f) {
    try {
      return UNSAFE.objectFieldOffset(f);
    } catch (Throwable var4) {
      try {
        return (long) objectFieldOffsetInternal.invoke(f);
      } catch (Throwable t1) {
        t1.printStackTrace();
        return 0L;
      }
    }
  }

  public static <T> T getFieldValue(Object target, String fieldName, Class<T> clazz) {
    try {
      return (T)getFieldValue(target.getClass().getDeclaredField(fieldName), target, clazz);
    } catch (Throwable e) {
      e.printStackTrace();
      return null;
    }
  }

  public static <T> T getFieldValue(Class<?> target, String fieldName, Class<T> clazz) {
    try {
      return (T)getFieldValue((Field)target.getDeclaredField(fieldName), (Object)null, clazz);
    } catch (Throwable e) {
      e.printStackTrace();
      return null;
    }
  }

  public static void setFieldValue(Object target, String fieldName, Object value) {
    try {
      setFieldValue(target.getClass().getDeclaredField(fieldName), target, value);
    } catch (Throwable e) {
      e.printStackTrace();
    }

  }

  public static void setFieldValue(Field f, Object target, Object value) {
    try {
      long offset;
      if (Modifier.isStatic(f.getModifiers())) {
        target = UNSAFE.staticFieldBase(f);
        offset = UNSAFE.staticFieldOffset(f);
      } else {
        offset = objectFieldOffset(f);
      }

      UNSAFE.putObject(target, offset, value);
    } catch (Throwable e) {
      e.printStackTrace();
    }

  }

  public static String getJarPath(Class<?> clazz) {
    String file = clazz.getProtectionDomain().getCodeSource().getLocation().getPath();
    if (!file.isEmpty()) {
      if (file.startsWith("union:")) {
        file = file.substring(6);
      }

      if (file.startsWith("/")) {
        file = file.substring(1);
      }

      file = file.substring(0, file.lastIndexOf(".jar") + 4);
      file = file.replaceAll("/", "\\\\");
    }

    return URLDecoder.decode(file, StandardCharsets.UTF_8);
  }

  public static void coexistenceCoreAndMod() {
    List<NamedPath> found = (List)getFieldValue(ModDirTransformerDiscoverer.class, "found", List.class);
    found.removeIf((namedPath) -> getJarPath(ClassUtil.class).equals(namedPath.paths()[0].toString()));
    ((EnumMap)getFieldValue(getFieldValue((Object)Launcher.INSTANCE, (String)"moduleLayerHandler", ModuleLayerHandler.class), "completedLayers", EnumMap.class)).values().forEach((layerInfo) -> {
      ModuleLayer layer = (ModuleLayer)getFieldValue(layerInfo, "layer", ModuleLayer.class);
      layer.modules().forEach((module) -> {
        if (module.getName().equals(ClassUtil.class.getModule().getName())) {
          Set<ResolvedModule> modules = new HashSet((Collection)getFieldValue((Object)layer.configuration(), (String)"modules", Set.class));
          Map<String, ResolvedModule> nameToModule = new HashMap((Map)getFieldValue((Object)layer.configuration(), (String)"nameToModule", Map.class));
          modules.remove(nameToModule.remove(ClassUtil.class.getModule().getName()));
          setFieldValue(layer.configuration(), (String)"modules", modules);
          setFieldValue(layer.configuration(), (String)"nameToModule", nameToModule);
        }

      });
    });
  }

  public static boolean checkClass(Object o) {
    return o.getClass().getName().startsWith("net.minecraft.");
  }

  public static void copyProperties(Class<?> clazz, Object source, Object target) {
    try {
      Field[] fields = clazz.getDeclaredFields();
      AccessibleObject.setAccessible(fields, true);

      for(Field field : fields) {
        if (!Modifier.isStatic(field.getModifiers())) {
          field.set(target, field.get(source));
        }
      }

    } catch (IllegalAccessException e) {
      throw new RuntimeException(e);
    }
  }

  public static void replaceClass(Object object, Class<?> targetClass) {
    if (object == null) {
      throw new NullPointerException("object==null");
    } else if (targetClass == null) {
      throw new NullPointerException("targetClass==null");
    } else {
      try {
        int klass_ptr = UnsafeAccess.UNSAFE.getIntVolatile(UnsafeAccess.UNSAFE.allocateInstance(targetClass), 8L);
        UnsafeAccess.UNSAFE.putIntVolatile(object, 8L, klass_ptr);
      } catch (InstantiationException ex) {
        throw new RuntimeException(ex);
      }
    }
  }

  public static <T, E> void fieldSetField(T instance, Class<? super T> cls, String fieldName, E val, String srg) {
    String[] remap = new String[]{srg, fieldName};
    String name = SharedConstants.IS_RUNNING_IN_IDE ? remap[1] : remap[0];

    try {
      ObfuscationReflectionHelper.setPrivateValue(cls, instance, val, name);
    } catch (Exception var8) {
    }

  }

  public static <E> Object getField(E instance, Class<? super E> cls, String fieldName, String srg) {
    String[] remap = new String[]{srg, fieldName};
    String name = SharedConstants.IS_RUNNING_IN_IDE ? remap[1] : remap[0];
    return ObfuscationReflectionHelper.getPrivateValue(cls, instance, name);
  }

  public static Object fieldMethod(Object instance, Class<?> cls, @NotNull String fieldName, Object[] objects, String srg, Class<?>... classes) {
    String name = SharedConstants.IS_RUNNING_IN_IDE ? fieldName : srg;

    try {
      return ObfuscationReflectionHelper.findMethod(cls, name, classes).invoke(instance, objects);
    } catch (InvocationTargetException | IllegalAccessException e) {
      throw new RuntimeException(e);
    }
  }

  public static void killFinalField(Field f) {
    try {
      f.setAccessible(true);
      Field modifiersField = Field.class.getDeclaredField("modifiers");
      modifiersField.setAccessible(true);
      modifiersField.setInt(f, f.getModifiers() & ~Modifier.FINAL);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  static {
    try {
      Class<?> internalUNSAFEClass = lookup.findClass("jdk.internal.misc.Unsafe");
      objectFieldOffsetInternal = lookup.findVirtual(internalUNSAFEClass, "objectFieldOffset", MethodType.methodType(Long.TYPE, Field.class)).bindTo(internalUNSAFE);
    } catch (Exception e) {
      e.printStackTrace();
    }

  }
}
