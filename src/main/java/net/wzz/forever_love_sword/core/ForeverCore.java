package net.wzz.forever_love_sword.core;

import com.mojang.logging.LogUtils;
import cpw.mods.modlauncher.LaunchPluginHandler;
import cpw.mods.modlauncher.Launcher;
import cpw.mods.modlauncher.api.IEnvironment;
import cpw.mods.modlauncher.api.ITransformationService;
import cpw.mods.modlauncher.api.ITransformer;
import cpw.mods.modlauncher.serviceapi.ILaunchPluginService;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

import java.util.*;

public class ForeverCore implements ITransformationService {
  public static final Logger LOGGER = LogUtils.getLogger();
  
  static {
    LaunchPluginHandler handler = ClassUtil.getFieldValue(Launcher.INSTANCE, "launchPlugins", LaunchPluginHandler.class);
    Map<String, ILaunchPluginService> plugins = (Map<String, ILaunchPluginService>) ClassUtil.getFieldValue(handler, "plugins", Map.class);
    Map<String, ILaunchPluginService> newMap = new HashMap<>();
    if (plugins == null)
      plugins = new HashMap<>();
    newMap.put("!Forever", new ForeverTransformer());
    for (String name : plugins.keySet())
      newMap.put(name, plugins.get(name));
    Iterator<Map.Entry<String, ILaunchPluginService>> iterator = plugins.entrySet().iterator();
    while (iterator.hasNext()) {
      Map.Entry<String, ILaunchPluginService> entry = iterator.next();
      String key = entry.getKey();
      ILaunchPluginService value = entry.getValue();
      if (ClassUtil.isModClass(value.getClass()) && !value.getClass().getName().startsWith("net.wzz.forever_love_sword")) {
        iterator.remove();
        newMap.remove(key, value);
        LOGGER.info("remove core {} ", value.getClass().getName());
      }
    }
    ClassUtil.setFieldValue(handler, "plugins", newMap);
    ClassUtil.coexistenceCoreAndMod();

  }
  
  @NotNull
  public String name() {
    return "forever";
  }
  
  public void initialize(IEnvironment environment) {}
  
  public void onLoad(IEnvironment env, Set<String> otherServices) {}

  @NotNull
  public List<ITransformer> transformers() {
    return List.of();
  }
}
