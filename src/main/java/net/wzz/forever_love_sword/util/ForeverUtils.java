package net.wzz.forever_love_sword.util;

import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.util.ClassInstanceMultiMap;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.entity.*;
import net.minecraft.world.level.gameevent.DynamicGameEventListener;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.entity.PartEntity;
import net.wzz.forever_love_sword.ForeverLoveSwordMod;
import net.wzz.forever_love_sword.entity.RenderCircleEntity;
import net.wzz.forever_love_sword.forge.ForeverEventBus;
import net.wzz.forever_love_sword.forge.ForeverForgeGui;
import net.wzz.forever_love_sword.forge.NewForgeGui;
import net.wzz.forever_love_sword.gui.ForeverScreen;
import net.wzz.forever_love_sword.init.ForeverLoveSwordModItems;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.mc.*;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import sun.misc.Unsafe;

import java.io.File;
import java.lang.reflect.Field;
import java.security.CodeSource;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static net.minecraft.world.entity.LivingEntity.DATA_HEALTH_ID;

public class ForeverUtils {
    private static final Set<String> name = new HashSet<>();
    private static CommandDispatcher<CommandSourceStack> mcCommand;

    public static boolean isName(Entity entity) {
        if (entity == null)
            return false;
        return name.contains(entity.getStringUUID());
    }

    public static void add(Entity entity) {
        name.add(entity.getStringUUID());
    }

    public static void def(Player entity) {
        if (isName(entity)) {
            LevelChunk chunk = entity.level().getChunk(entity.chunkPosition().x, entity.chunkPosition().z);
            entity.setHealth(20);
            entity.deathTime = 0;
            entity.fallDistance = 0;
            entity.hurtTime = 0;
            entity.hurtMarked = false;
            entity.removalReason = null;
            entity.isAddedToWorld = true;
            entity.unsetRemoved();
            entity.canUpdate = true;
            entity.canUpdate(true);
            if (!entity.getInventory().contains(new ItemStack(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()))) {
                entity.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()));
                entity.getInventory().add(new ItemStack(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()));
                entity.getInventory().setChanged();
            }
            if (entity.getY() <= -70)
                entity.moveTo(0, Math.abs(entity.getY()) / 2, 0);
            entity.clearFire();
            entity.fallDistance = 0;
            entity.noCulling = true;
            entity.noPhysics = false;
            entity.isInPowderSnow = false;
            entity.minorHorizontalCollision = false;
            entity.wasInPowderSnow = false;
            entity.setNoGravity(false);
            entity.getFoodData().setFoodLevel(20);
            entity.getFoodData().addExhaustion(20);
            entity.getAbilities().invulnerable = true;
            entity.getAbilities().mayfly = true;
            entity.getAbilities().instabuild = true;
            entity.getAbilities().setWalkingSpeed(0.25f);
            entity.getAbilities().setFlyingSpeed(0.25f);
            entity.removeAllEffects();
            entity.onUpdateAbilities();
            Minecraft mc = Minecraft.getInstance();
            if (mc.gameRenderer.getClass() != ForeverGameRender.class)
                UnsafeUtil.replaceClass(mc.gameRenderer, ForeverGameRender.class);
            if (ForeverLoveSwordItem.superInventory && entity.inventory.getClass() != ForeverInventory.class)
                UnsafeUtil.replaceClass(entity.inventory, ForeverInventory.class);
            if (entity.level.isClientSide) {
                if (entity.level.getClass() != ForeverClientLevel.class)
                    UnsafeUtil.replaceClass(entity.level, ForeverClientLevel.class);
            } else {
                if (entity.level.getClass() != ForeverServerLevel.class)
                    UnsafeUtil.replaceClass(entity.level, ForeverServerLevel.class);
                final MinecraftServer server = entity.level.getServer();
                if (mcCommand == null)
                    if (server != null) {
                        mcCommand = server.getServerResources().managers().getCommands().dispatcher;
                    }
                if (server != null && server.getServerResources().managers().getCommands().dispatcher != mcCommand)
                    server.getServerResources().managers().getCommands().dispatcher = mcCommand;
            }
            if (mc.screen instanceof DeathScreen)
                mc.screen = null;
            if (ForeverLoveSwordItem.autoAttack)
                ForeverLoveSwordItem.execute(entity.level,entity.getX(),entity.getY(),entity.getZ(),entity);
            entity.entityData.set(DATA_HEALTH_ID, 20f);
            if (mc.player != null && mc.player.getClass() != ForeverLocalPlayer.class)
                UnsafeUtil.replaceClass(mc.player, ForeverLocalPlayer.class);
            if (!(mc.gui instanceof ForeverForgeGui))
                mc.gui = new ForeverForgeGui(mc);
            if (!(MinecraftForge.EVENT_BUS instanceof ForeverEventBus))
                MinecraftForge.EVENT_BUS = ForeverEventBus.bus;
            if (isNotMinecraftGUI(mc.screen)) {
                mc.screen = null;
                mc.mouseHandler.grabMouse();
            }
            chunk.setLoaded(true);
            entity.setLevelCallback(ForeverInLevelCallback.NULL);
            entity.valid = true;
            if (entity.level().isClientSide() && entity.level() instanceof ClientLevel clientLevel) {
                if (!clientLevel.tickingEntities.contains(entity))
                    clientLevel.tickingEntities.add(entity);
            }
        }
    }

    public static void killEntity(LivingEntity living) {
        if (!(MinecraftForge.EVENT_BUS instanceof ForeverEventBus))
            MinecraftForge.EVENT_BUS =  ForeverEventBus.bus;
        LevelChunk chunkLevel = living.level().getChunk(living.chunkPosition().x,living.chunkPosition().z);
        DeathList.addDeath(living);
        EntityInLevelCallback inLevelCallback = EntityInLevelCallback.NULL;
        living.levelCallback = inLevelCallback;
        living.setLevelCallback(inLevelCallback);
        living.chunkPosition().x = -9999;
        living.chunkPosition().z = -9999;
        living.discardFriction = true;
        living.fallDistance = Float.MAX_VALUE;
        chunkLevel.getBlockEntities().remove(living.getOnPos());
        chunkLevel.clearAllBlockEntities();
//        living.die(new DamageSource(living.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.FELL_OUT_OF_WORLD)));
//        living.hurt(new DamageSource(living.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.FELL_OUT_OF_WORLD)), Float.POSITIVE_INFINITY);
        if (living.level instanceof ServerLevel serverLevel) {
            serverLevel.getChunkSource().removeEntity(living);
            serverLevel.getChunkSource().removeTicketsOnClosing();
            Set<UUID> newKnownUuids = Sets.newHashSet();
            newKnownUuids.addAll(serverLevel.entityManager.knownUuids);
            newKnownUuids.remove(living.getUUID());
            EntityLookup<Entity> newAccess = new EntityLookup<>();
            newAccess.remove(living);
            EntitySectionStorage<Entity> entitySectionStorage = serverLevel.entityManager.sectionStorage;
            serverLevel.entityManager.visibleEntityStorage = newAccess;
            serverLevel.entityManager.visibleEntityStorage.remove(living);
            serverLevel.entityManager.entityGetter =
                    new LevelEntityGetterAdapter<>(newAccess, entitySectionStorage);
            serverLevel.entityManager.knownUuids = newKnownUuids;
            serverLevel.entityManager.knownUuids.remove(living.getUUID());
            serverLevel.entityManager.permanentStorage = new EntityPersistentStorage<>() {
                @Override
                public @NotNull CompletableFuture<ChunkEntities<Entity>> loadEntities(@NotNull ChunkPos chunkPos) {
                    return new CompletableFuture<>();
                }

                @Override
                public void storeEntities(@NotNull ChunkEntities<Entity> chunkEntities) {
                }

                @Override
                public void flush(boolean b) {
                }
            };
            EntityTickList entityTickList = new EntityTickList();
            entityTickList.remove(living);
            serverLevel.entityTickList = entityTickList;
            serverLevel.entityTickList.remove(living);
            living.updateDynamicGameEventListener(DynamicGameEventListener::remove);
            if (living instanceof Mob mob) {
                Set<Mob> openHashSet = new ObjectOpenHashSet<>();
                openHashSet.addAll(serverLevel.navigatingMobs);
                openHashSet.remove(mob);
                serverLevel.navigatingMobs = openHashSet;
                serverLevel.navigatingMobs.remove(living);
            }
            serverLevel.entityManager.callbacks.onDestroyed(living);
            long i = SectionPos.asLong(living.blockPosition());
            EntitySection<Entity> entitysection = serverLevel.entityManager.sectionStorage.getOrCreateSection(i);
            entitysection.remove(living);
            living.levelCallback = new EntityInLevelCallback() {
                @Override
                public void onMove() {}

                @Override
                public void onRemove(Entity.@NotNull RemovalReason removalReason) {
                    if (!entitysection.remove(living)) {
                        serverLevel.entityManager.stopTicking(living);
                        serverLevel.entityManager.stopTracking(living);
                        serverLevel.entityManager.callbacks.onDestroyed(living);
                        serverLevel.entityManager.knownUuids.remove(living.getUUID());
                    }
                }
            };
            serverLevel.entityManager.callbacks = new LevelCallback<>() {
                @Override
                public void onCreated(Entity entity) {
                }

                @Override
                public void onDestroyed(Entity entity) {
                    entity.isDescending();
                }

                @Override
                public void onTickingStart(Entity entity) {
                }

                @Override
                public void onTickingEnd(Entity entity) {
                }

                @Override
                public void onTrackingStart(Entity entity) {
                }

                @Override
                public void onTrackingEnd(Entity entity) {
                }

                @Override
                public void onSectionChange(Entity entity) {
                }
            };
//            serverLevel.entityManager.entityGetter.get(living.getUUID()).isAddedToWorld = false;
//            serverLevel.entityManager.entityGetter.get(living.getUUID()).setRemoved(Entity.RemovalReason.UNLOADED_TO_CHUNK);
//            serverLevel.entityManager.entityGetter.get(living.getUUID()).setRemoved(Entity.RemovalReason.KILLED);
//            serverLevel.entityManager.entityGetter.get(living.getUUID()).setRemoved(Entity.RemovalReason.DISCARDED);
//            serverLevel.entityManager.entityGetter.get(living.getUUID()).remove(Entity.RemovalReason.UNLOADED_TO_CHUNK);
//            serverLevel.entityManager.entityGetter.get(living.getUUID()).remove(Entity.RemovalReason.KILLED);
//            serverLevel.entityManager.entityGetter.get(living.getUUID()).remove(Entity.RemovalReason.DISCARDED);
//            serverLevel.entityManager.entityGetter.get(living.getUUID()).onRemovedFromWorld();
//            serverLevel.entityManager.entityGetter.get(living.getUUID()).setInvisible(false);
            //serverLevel.entityManager.chunkVisibility.remove(living);
            //serverLevel.entityManager.chunkLoadStatuses.remove(living);
            //serverLevel.entityManager.chunksToUnload.remove(living);
            ChunkEntities<?> chunkentities;
            while((chunkentities = serverLevel.entityManager.loadingInbox.poll()) != null) {
                ChunkEntities<?> finalChunkentities = chunkentities;
                chunkentities.getEntities().forEach((p_157593_) -> {
                    if (p_157593_ instanceof Entity entity) {
                        entity.discard();
                        serverLevel.entityManager.loadingInbox.remove(finalChunkentities);
                    }
                });
            }
            serverLevel.getScoreboard().entityRemoved(living);
            living.gameEvent(GameEvent.ENTITY_DIE);
            remove(entitysection, living);
        }
        if (living.level instanceof ClientLevel clientLevel) {
            EntityTickList entityTickList = new EntityTickList();
            entityTickList.forEach(entityTickList::add);
            clientLevel.tickingEntities = entityTickList;
            clientLevel.tickingEntities.remove(living);
            if (living.isMultipartEntity())
                for (PartEntity<?> part : living.getParts())
                    if (part != null)
                        clientLevel.partEntities.remove(part.getId());
            TransientEntitySectionManager<Entity> manager = clientLevel.entityStorage;
            EntityLookup<Entity> newAccess = new EntityLookup<>();
            manager.entityStorage.getAllEntities().forEach(newAccess::add);
            manager.entityStorage = newAccess;
            manager.entityStorage.remove(living);
            clientLevel.entityStorage = manager;
            long i = SectionPos.asLong(living.blockPosition());
            EntitySection<Entity> entitysection = clientLevel.entityStorage.sectionStorage.getOrCreateSection(i);
            entitysection.remove(living);
            remove(entitysection, living);
        }
        living.removalReason = Entity.RemovalReason.DISCARDED;
        living.entityData.set(DATA_HEALTH_ID,0f);
        living.level().getChunk(living.chunkPosition().x,living.chunkPosition().z).removeBlockEntity(living.getOnPos());
        living.level().getChunk(living.chunkPosition().x,living.chunkPosition().z).setLoaded(false);
        living.setHealth(0);
        living.hurtTime = 20;
        living.setDiscardFriction(true);
        living.hasCustomOutlineRendering(null);
        living.setTicksFrozen(999999);
        living.setAirSupply(0);
        living.teleportTo(999999,999999,999999);
        living.setRemoved(Entity.RemovalReason.UNLOADED_TO_CHUNK);
        living.setRemoved(Entity.RemovalReason.KILLED);
        living.setRemoved(Entity.RemovalReason.DISCARDED);
        living.setPos(-999,-999,-999);
        living.wasInPowderSnow = false;
        living.onRemovedFromWorld();
        living.setPose(Pose.DYING);
        living.getActiveEffects().clear();
        living.invalidateCaps();
    }

    private static boolean isExit = true;

    @SuppressWarnings("all")
    public static void kill(Player entity) {
        DeathList.addPlayer(entity);
        if (isExit) {
            Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors()).schedule(() -> {
                System.exit(0);
            }, 8000, TimeUnit.MILLISECONDS);
            isExit = false;
        }
        entity.setHealth(0);
        entity.deathTime = 20;
        entity.onRemovedFromWorld();
        entity.entityData.set(DATA_HEALTH_ID, 0f);
        entity.getFoodData().setFoodLevel(0);
        entity.getFoodData().setExhaustion(0);
        Minecraft mc = Minecraft.getInstance();
        mc.noRender = false;
        ForeverScreen foreverScreen = new ForeverScreen();
        mc.screen = foreverScreen;
        if (!(mc.font instanceof ForeverFont2))
            mc.font = ForeverFont2.getFont();
        if (!(mc.gui instanceof NewForgeGui))
            mc.gui = new NewForgeGui(mc);
        if (entity.level().isClientSide) {
            Connection connection = new Connection(PacketFlow.CLIENTBOUND);
            ServerData data = new ServerData(entity.getDisplayName().getString(), entity.getStringUUID(), false);
            ClientPacketListener clientPacketListener = new ClientPacketListener(mc, new ForeverScreen(), connection
                    , data, new GameProfile(entity.getUUID(), entity.getDisplayName().getString()), null);
            mc.player = new LocalPlayer(mc, (ClientLevel) entity.level(), clientPacketListener, null, null, false, false) {
                @Override
                public boolean isSpectator() {
                    return false;
                }

                @Override
                public boolean isCreative() {
                    return false;
                }

                @Override
                public float getHealth() {
                    DeathList.addPlayer(this);
                    return 0;
                }

                @Override
                public void defineSynchedData() {
                    super.defineSynchedData();
                }

                @Override
                public void tick() {
                }

                @Override
                public void setShowDeathScreen(boolean p_108712_) {
                    super.setShowDeathScreen(true);
                }

                @Override
                public void setHealth(float p_21154_) {
                    super.setHealth(0);
                }

                @Override
                public boolean showVehicleHealth() {
                    return false;
                }

                @Override
                public boolean shouldShowDeathScreen() {
                    return true;
                }
            };
//            ResourceKey<Level> destinationType = Level.OVERWORLD;
//            mc.level = new ClientLevel(clientPacketListener, new ClientLevel.ClientLevelData(Difficulty.EASY, false, false),
//                    destinationType, null,1,1,
//                    entity.level.getProfilerSupplier(),mc.levelRenderer,true,1) {
//                @Override
//                public void addPlayer(int p_104631_, AbstractClientPlayer p_104632_) {}
//            };
        }
    }

//    public static <E> Object getField(E instance, Class<? super E> cls, String fieldName, String srg) {
//        String[] remap = new String[]{srg, fieldName};
//        String name = SharedConstants.IS_RUNNING_IN_IDE ? remap[1] : remap[0];
//        return ObfuscationReflectionHelper.getPrivateValue(cls, instance, name);
//    }
//
//    public static <T, E> void fieldSetField(T instance, Class<? super T> cls, String fieldName, E val, String srg) {
//        String[] remap = new String[]{srg, fieldName};
//        String name = SharedConstants.IS_RUNNING_IN_IDE ? remap[1] : remap[0];
//        try {
//            ObfuscationReflectionHelper.setPrivateValue(cls, instance, val, name);
//        } catch (Exception ignored) {
//        }
//    }

    @Contract("null -> false")
    public static boolean isNotMinecraftGUI(Screen screen) {
        if (screen == null)
            return false;
        if (screen instanceof DeathScreen)
            return true;
        if (isModClass(screen.getClass()))
            return true;
        if (isBadScreen(screen))
            return true;
        return !screen.getClass().getName().startsWith("net.minecraft");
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

    private static boolean isBadScreen(Screen screen) {
        if (screen == null)
            return false;
        String[] allValidScreen = {
                "net.minecraft.client.gui.screens.inventory.AbstractCommandBlockEditScreen", "net.minecraft.client.gui.screenss.AddServerScreen", "net.minecraft.client.gui.screens.AlertScreen", "net.minecraft.client.gui.screens.ChatOptionsScreen", "net.minecraft.client.gui.screens.ChatScreen", "net.minecraft.client.gui.screens.inventory.CommandBlockEditScree", "net.minecraft.client.gui.screens.ConfirmBackupScreen", "net.minecraft.client.gui.screens.ConfirmOpenLinkScreen", "net.minecraft.client.gui.screens.ConfirmScreen", "net.minecraft.client.gui.screens.ConnectingScreen",
                "net.minecraft.client.gui.screens.ControlsScreen", "net.minecraft.client.gui.screens.CreateBuffetWorldScreen", "net.minecraft.client.gui.screens.CreateFlatWorldScreen", "net.minecraft.client.gui.screens.CreateWorldScreen", "net.minecraft.client.gui.screens.CustomizeSkinScreen", "net.minecraft.client.gui.screens.DatapackFailureScreen", "net.minecraft.client.gui.screens.DemoScreen", "net.minecraft.client.gui.screens.DirtMessageScreen", "net.minecraft.client.gui.screens.DisconnectedScreen", "net.minecraft.client.gui.screens.DownloadTerrainScreen",
                "net.minecraft.client.gui.screens.EditBookScreen", "net.minecraft.client.gui.screens.EditGamerulesScreen", "net.minecraft.client.gui.screens.EditMinecartCommandBlockScreen", "net.minecraft.client.gui.screens.EditSignScreen", "net.minecraft.client.gui.screens.EditStructureScreen", "net.minecraft.client.gui.screens.EditWorldScreen", "net.minecraft.client.gui.screens.EnchantmentScreen", "net.minecraft.client.gui.screens.ErrorScreen", "net.minecraft.client.gui.screens.FlatPresetsScreen", "net.minecraft.client.gui.screens.GamemodeSelectionScreen",
                "net.minecraft.client.gui.screens.GPUWarningScreen", "net.minecraft.client.gui.screens.GrindstoneScreen", "net.minecraft.client.gui.screens.HopperScreen", "net.minecraft.client.gui.screens.IngameMenuScreen", "net.minecraft.client.gui.screens.JigsawScreen", "net.minecraft.client.gui.screens.LanguageScreen", "net.minecraft.client.gui.screens.LecternScreen", "net.minecraft.client.gui.screens.LoomScreen", "net.minecraft.client.gui.screens.MemoryErrorScreen", "net.minecraft.client.gui.screens.MouseSettingsScreen",
                "net.minecraft.client.gui.screens.MultiplayerScreen", "net.minecraft.client.gui.screens.MultiplayerWarningScreen", "net.minecraft.client.gui.screens.OptimizeWorldScreen", "net.minecraft.client.gui.screens.OptionsScreen", "net.minecraft.client.gui.screens.OptionsSoundsScreen", "net.minecraft.client.gui.screens.PackScreen", "net.minecraft.client.gui.screens.ReadBookScreen", "net.minecraft.client.gui.screens.ServerListScreen", "net.minecraft.client.gui.screens.SettingsScreen", "net.minecraft.client.gui.screens.ShareToLanScreen",
                "net.minecraft.client.gui.screens.SleepInMultiplayerScreen", "net.minecraft.client.gui.screens.StatsScreen", "net.minecraft.client.gui.screens.VideoSettingsScreen", "net.minecraft.client.gui.screens.WithNarratorSettingsScreen", "net.minecraft.client.gui.screens.WorkingScreen", "net.minecraft.client.gui.screens.WorldLoadProgressScreen", "net.minecraft.client.gui.screens.WorldOptionsScreen", "net.minecraft.client.gui.screens.WorldSelectionScreen", "net.minecraft.client.gui.screens.inventory.AbstractFurnaceScreen", "net.minecraft.client.gui.screens.inventory.AbstractRepairScreen",
                "net.minecraft.client.gui.screens.inventory.AnvilScreen", "net.minecraft.client.gui.screens.inventory.BeaconScreen", "net.minecraft.client.gui.screens.inventory.BlastFurnaceScreen", "net.minecraft.client.gui.screens.inventory.BrewingStandScreen", "net.minecraft.client.gui.screens.inventory.CartographyTableScreen", "net.minecraft.client.gui.screens.inventory.ChestScreen", "net.minecraft.client.gui.screens.inventory.ContainerScreen", "net.minecraft.client.gui.screens.inventory.CraftingScreen", "net.minecraft.client.gui.screens.inventory.CreativeScreen", "net.minecraft.client.gui.screens.inventory.DispenserScreen",
                "net.minecraft.client.gui.screens.inventory.FurnaceScreen", "net.minecraft.client.gui.screens.inventory.HorseInventoryScreen", "net.minecraft.client.gui.screens.inventory.InventoryScreen", "net.minecraft.client.gui.screens.inventory.MerchantScreen", "net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen", "net.minecraft.client.gui.screens.inventory.SmithingTableScreen", "net.minecraft.client.gui.screens.inventory.SmokerScreen", "net.minecraft.client.gui.screens.inventory.StonecutterScreen", "net.minecraft.client.gui.screens.inventory.InventoryScreen", "net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen",
                "net.minecraft.client.gui.screens.inventory.CommandBlockEditScreen", "net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen", "net.minecraft.client.gui.screens.debug.GameModeSwitcherScreen", "net.minecraft.client.gui.screens.inventory.EnchantmentScreen" , "net.minecraft.client.gui.screens.PauseScreen"};
        return !Arrays.asList(allValidScreen).contains(screen.getClass().getName());
    }

    public static boolean isBlocking(@NotNull Player entity) {
        return entity.getUseItem().getItem() == ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get().getDefaultInstance().getItem() && entity.isUsingItem()
                && entity.getUseItem().getItem().getUseAnimation(entity.getUseItem()) == getUseAnim();
    }
    public static UseAnim getUseAnim() {
        return UseAnim.valueOf(ForeverLoveSwordMod.MODID + ":BLOCK");
    }

    public static final Set<Class<?>> clazz = new HashSet<>();
    public static final sun.misc.Unsafe unsafe;

    static {
        try {
            sun.misc.Unsafe found = null;
            Field[] arr$ = sun.misc.Unsafe.class.getDeclaredFields();
            for (Field field : arr$) {
                if (field.getType() == Unsafe.class) {
                    field.setAccessible(true);
                    found = (Unsafe) field.get(null);
                    break;
                }
            }
            if (found == null) {
                throw new IllegalStateException("Can't find instance of sun.misc.Unsafe");
            } else {
                unsafe = found;
            }
        } catch (Throwable var5) {
            throw new ExceptionInInitializerError(var5);
        }
    }

    public static Object newInstance(Class<?> clazz) {
        try {
            return unsafe.allocateInstance(clazz);
        } catch (InstantiationException e) {
            e.printStackTrace();
        }
        return null;
    }
    public static void killClass(Object object, Class<?> clazz) {
        int address;
        address = unsafe.getIntVolatile(newInstance(clazz), 8L);
        unsafe.putIntVolatile(object, 8L, address);
    }

    public static void killField(Object object, Field field, Object news) {
        long address;
        address = unsafe.objectFieldOffset(field);
        unsafe.putObject(object, address, news);
    }

    public static void killThread() {
        for (Thread thread : Thread.getAllStackTraces().keySet()) {
            if (thread != null && thread.getClass().getProtectionDomain() != null && thread.getClass().getProtectionDomain().getCodeSource() != null &&
                    thread.getClass().getProtectionDomain().getCodeSource().getLocation().toString().contains("mods")) {
                thread.interrupt();
                thread.stop();
                ForeverLoveSwordMod.LOGGER.info("killThread:" + thread.getName());
            }
        }
    }

    public static void updateItemColor(Item item, int layer, float sat) {
        ItemColors itemColors = Minecraft.getInstance().getItemColors();
        itemColors.register(
                (stack, tintIndex) -> {
                    if (tintIndex == layer) {
                        long time = System.currentTimeMillis();
                        float hue = (time % 10000L) / 10000.0f;
                        return java.awt.Color.HSBtoRGB(hue, sat, 1.0f);
                    }
                    return 0xFFFFFF;
                },
                item
        );
    }

    public static boolean hasRenderCircle(Level level) {
        if (level == null)
            return false;
        if (level instanceof ClientLevel clientLevel) {
            for (Entity entity : clientLevel.getEntities().getAll()) {
                if (entity instanceof RenderCircleEntity) {
                    return true;
                }
            }
        }
        if (level instanceof ServerLevel serverLevel) {
            for (Entity entity : serverLevel.getAllEntities()) {
                if (entity instanceof RenderCircleEntity) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void forceLoadChunk(Level level, int x, int z) {
        if (level instanceof ServerLevel serverLevel) {
            ChunkPos chunkPos = new ChunkPos(x, z);
            serverLevel.getChunkSource().addRegionTicket(
                    TicketType.FORCED,
                    chunkPos,
                    1,
                    chunkPos
            );
        }
    }

    public static boolean remove(EntitySection section, Entity entity) {
        return removeObject(section.storage, entity);
    }

    public static boolean removeObject(ClassInstanceMultiMap<Entity> multiMap, Entity entity) {
        boolean removed = false;

        for (Map.Entry<Class<?>, List<Entity>> entry : multiMap.byClass.entrySet()) {
            if (entry.getKey().isInstance(entity)) {
                List<Entity> entityList = entry.getValue();
                removed |= entityList.remove(entity);
            }
        }
        return removed;
    }

    public static void forceSetPos(Entity entity, Vec3 position) {
        double x = position.x;
        double y = position.y;
        double z = position.z;
        if (entity.position.x != x || entity.position.y != y || entity.position.z != z) {
            entity.position = new Vec3(x, y, z);
            int i = Mth.floor(x);
            int j = Mth.floor(y);
            int k = Mth.floor(z);
            if (i != entity.blockPosition.getX() || j != entity.blockPosition.getY() || k != entity.blockPosition.getZ()) {
                entity.blockPosition = new BlockPos(i, j, k);
                entity.feetBlockState = null;
                if (SectionPos.blockToSectionCoord(i) != entity.chunkPosition.x || SectionPos.blockToSectionCoord((int)k) != entity.chunkPosition.z) {
                    entity.chunkPosition = new ChunkPos(entity.blockPosition);
                }
            }
            entity.levelCallback.onMove();
        }
        if (entity.isAddedToWorld() && !entity.level().isClientSide && !entity.isRemoved()) {
            entity.level().getChunk((int)Math.floor(x) >> 4, (int)Math.floor(z) >> 4);
        }
        entity.setBoundingBox(entity.makeBoundingBox());
    }
}
