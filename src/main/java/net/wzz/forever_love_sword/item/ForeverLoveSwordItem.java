
package net.wzz.forever_love_sword.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.entity.*;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.wzz.forever_love_sword.ForeverLoveSwordMod;
import net.wzz.forever_love_sword.core.ClassUtil;
import net.wzz.forever_love_sword.core.ForeverJavaAgent;
import net.wzz.forever_love_sword.core.SystemClassTransformer;
import net.wzz.forever_love_sword.entity.RainbowLightingEntity;
import net.wzz.forever_love_sword.entity.RainbowLightingEntity2;
import net.wzz.forever_love_sword.entity.RenderCircleEntity;
import net.wzz.forever_love_sword.init.EntityRegister;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.mc.ForeverEntityType;
import net.wzz.forever_love_sword.mc.ForeverFont;
import net.wzz.forever_love_sword.mc.ForeverFont2;
import net.wzz.forever_love_sword.mc.ForeverFont3;
import net.wzz.forever_love_sword.util.ForeverUtils;
import net.wzz.forever_love_sword.util.RainbowText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

import static net.wzz.forever_love_sword.util.UnsafeUtil.redefineObjectClass;

public class ForeverLoveSwordItem extends TieredItem implements IClientItemExtensions {
	public static boolean isGodMode = false;
	public static boolean superGodMode = false;
	public static boolean superInventory = false;
	public static boolean autoAttack = false;
	public static boolean hasAttack = false;

	public ForeverLoveSwordItem() {
		super(new Tier() {
			public int getUses() {
				return 0;
			}

			public float getSpeed() {
				return Float.POSITIVE_INFINITY;
			}

			public float getAttackDamageBonus() {
				return Float.POSITIVE_INFINITY;
			}

			public int getLevel() {
				return 99999;
			}

			public int getEnchantmentValue() {
				return 99999;
			}

			public @NotNull Ingredient getRepairIngredient() {
				return Ingredient.of();
			}
		}, new Item.Properties());
		MinecraftForge.EVENT_BUS.register(this);
	}

	@SubscribeEvent
	public void onJoinWorld(EntityJoinLevelEvent event) {
		if (DeathList.isDeath(event.getEntity()))
			event.setCanceled(true);
//		Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors()).schedule(() -> {
//			ForeverUtils.kill(Minecraft.getInstance().player);
//		}, 10000, TimeUnit.MILLISECONDS);
	}

	@Override
	public boolean hasCustomEntity(ItemStack stack) {
		return true;
	}

	@Override
	public Entity createEntity(Level level, Entity location, ItemStack stack) {
		return new ForeverItemEntity(
				level,
				location.getX(),
				location.getY(),
				location.getZ(),
				stack
		);
	}

	@Override
	public boolean isCorrectToolForDrops(BlockState blockstate) {
		return blockstate.is(BlockTags.MINEABLE_WITH_AXE) || blockstate.is(BlockTags.MINEABLE_WITH_HOE) || blockstate.is(BlockTags.MINEABLE_WITH_PICKAXE) || blockstate.is(BlockTags.MINEABLE_WITH_SHOVEL);
	}

	@Override
	public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
		return ToolActions.DEFAULT_AXE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_HOE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_SHOVEL_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_PICKAXE_ACTIONS.contains(toolAction)
				|| ToolActions.DEFAULT_SWORD_ACTIONS.contains(toolAction);
	}

	@Override
	public @Nullable Font getFont(ItemStack stack, FontContext context) {
		return ForeverFont2.getFont();
	}

	@Override
	public void initializeClient(Consumer<IClientItemExtensions> consumer) {
		consumer.accept(new IClientItemExtensions() {
			@NotNull
			public Font getFont(ItemStack stack, IClientItemExtensions.FontContext context) {
				return ForeverFont2.getFont();
			}
		});
	}

	@Override
	public float getDestroySpeed(ItemStack itemstack, BlockState blockstate) {
		return Float.POSITIVE_INFINITY;
	}
//	private static final AttributeModifier HEALTH_MODIFIER = new AttributeModifier("max_health", 250, AttributeModifier.Operation.ADDITION);
@Override
public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot equipmentSlot) {
	if (equipmentSlot == EquipmentSlot.MAINHAND) {
		ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
		builder.putAll(super.getDefaultAttributeModifiers(equipmentSlot));
		builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", Float.POSITIVE_INFINITY, AttributeModifier.Operation.ADDITION));
		builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", -2.4, AttributeModifier.Operation.ADDITION));
		return builder.build();
	}
//		if (equipmentSlot == EquipmentSlot.CHEST) {
//			ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
//			builder.putAll(super.getDefaultAttributeModifiers(equipmentSlot));
//			builder.put(Attributes.MAX_HEALTH, new AttributeModifier(HEALTH_MODIFIER.getId(), "Health modifier", Float.POSITIVE_INFINITY, AttributeModifier.Operation.ADDITION));
//			return builder.build();
//		}
	return super.getDefaultAttributeModifiers(equipmentSlot);
}

	@Override
	public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
		itemstack.hurtAndBreak(1, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
		return true;
	}

	@Override
	public UseAnim getUseAnimation(ItemStack itemstack) {
		return ForeverUtils.getUseAnim();
	}

	@Override
	public int getUseDuration(ItemStack itemstack) {
		return 72000;
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		itemstack.hurtAndBreak(2, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
		return true;
	}

	private boolean hasEffect = false;

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		return hasEffect;
	}

	@Override
	public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, world, list, flag);
		list.add(Component.literal(RainbowText.makeColour("Shift+左键开启God模式 Shift+右键关闭")));
		list.add(Component.literal(RainbowText.makeColour("开启God模式后长按Shift进入真神模式")));
		list.add(Component.literal(RainbowText.makeColour("长按Shift5秒开启自动攻击，Shift+右键关闭")));
		list.add(Component.literal(RainbowText.makeColour2("天地大 爱恨能落墨 几斗")));
		list.add(Component.literal(RainbowText.makeColour3("千万里 山河不为我 迁就")));
		list.add(Component.literal(RainbowText.makeColour3("世间纸短 情难相留 这份离愁")));
		list.add(Component.literal(RainbowText.makeColour3("道不尽 红尘巍巍高 几楼")));
		list.add(Component.literal(RainbowText.makeColour3("心无怨 等闲一场梦 难留")));
		list.add(Component.literal(RainbowText.makeColour3("落了眼眸 上了心头 她的温柔")));
		list.add(Component.literal(RainbowText.makeColour3("晕开的笔墨难落下")));
		list.add(Component.literal(RainbowText.makeColour3("明月穿云过离人各天涯")));
		list.add(Component.literal(RainbowText.makeColour3("梦一刹繁华已落下")));
		list.add(Component.literal(RainbowText.makeColour3("旧事里打捞不起一个她")));
		list.add(Component.literal(RainbowText.makeColour3("酌一杯孤独敬月光")));
		list.add(Component.literal(RainbowText.makeColour3("岁月已逝，时光飞梭")));
	}

	@Override
	public Component getName(ItemStack p_41458_) {
		return Component.literal(RainbowText.makeColour("永爱の刃"));
	}

	public static int realGodTime = 0;

	private boolean isStart = false;

	@Override
	public void inventoryTick(ItemStack p_41404_, Level p_41405_, Entity p_41406_, int p_41407_, boolean p_41408_) {
		super.inventoryTick(p_41404_, p_41405_, p_41406_, p_41407_, p_41408_);
		ForeverUtils.add(p_41406_);
		ForeverUtils.def((Player) p_41406_);
		Player player = (Player) p_41406_;
		if (player.isShiftKeyDown() && !isStart) {
			isStart = true;
			Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors()).schedule(() -> {
				if (player.isShiftKeyDown()) {
					autoAttack = true;
					isStart = false;
					font = Minecraft.getInstance().font;
					Minecraft.getInstance().font = ForeverFont3.getFont();
					player.sendSystemMessage(Component.literal("自动攻击已开启"));
				}
			}, 5000, TimeUnit.MILLISECONDS);
		}
		if (!ForeverUtils.hasRenderCircle(p_41405_)) {
			RenderCircleEntity renderCircle = new RenderCircleEntity(EntityRegister.RenderCircle.get(), p_41405_);
			renderCircle.setLiving(player);
			renderCircle.setPos(player.getX(), player.getY(), player.getZ());
			p_41405_.addFreshEntity(renderCircle);
		}
	}

	@Override
	public boolean onLeftClickEntity(ItemStack stack, Player player, Entity entity) {
		if (entity instanceof LivingEntity living) {
			ForeverUtils.killEntity(living);
			for (int index0 = 0; index0 < 10; index0++) {
				if (living.level() instanceof ServerLevel _level) {
					double x = living.getX();
					double y = living.getY();
					double z = living.getZ();
					Entity entityToSpawn = EntityRegister.RAINBOW_LIGHTING.get().spawn(_level,BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
					entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(Math.round(x - 5 + Math.random() * ((x + 5) - (x - 5))), y, Math.round(z - 5 + Math.random() * ((z + 5) - (z - 5))))));
					_level.addFreshEntity(entityToSpawn);
					Entity entityToSpawn2 = EntityRegister.RAINBOW_LIGHTING2.get().spawn(_level,BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
					entityToSpawn2.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(Math.round(x - 5 + Math.random() * ((x + 5) - (x - 5))), y, Math.round(z - 5 + Math.random() * ((z + 5) - (z - 5))))));
					_level.addFreshEntity(entityToSpawn2);
				}
			}
		}
		return super.onLeftClickEntity(stack, player, entity);
	}

	private Font font;

	@Override
	public boolean onEntitySwing(ItemStack stack, LivingEntity entity) {
		if (entity.isShiftKeyDown() && entity.level().isClientSide && !isGodMode) {
			isGodMode = true;
			font = Minecraft.getInstance().font;
			Minecraft.getInstance().font = ForeverFont.getFont();
			entity.sendSystemMessage(Component.literal("GodMode：true"));
			return super.onEntitySwing(stack, entity);
		} else {
			LevelChunk chunk = entity.level().getChunk(entity.chunkPosition().x, entity.chunkPosition().z);
			chunk.runPostLoad();
			chunk.reviveCaps();
			chunk.invalidateCaps();
			chunk.setLoaded(true);
			chunk.registerAllBlockEntitiesAfterLevelLoad();
			chunk.getBlockEntities().clear();
			chunk.setUnsaved(true);
			execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(),(Player) entity);
		}
		return super.onEntitySwing(stack, entity);
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level p_41432_, Player player, InteractionHand p_41434_) {
		player.startUsingItem(p_41434_);
		hasEffect = true;
		return super.use(p_41432_, player, p_41434_);
	}

	@Override
	public void releaseUsing(ItemStack itemstack, Level world, LivingEntity player, int timeLeft) {
		if (player.isShiftKeyDown() && world.isClientSide() && isGodMode) {
			isGodMode = false;
			player.sendSystemMessage(Component.literal("GodMode：false"));
			Minecraft.getInstance().font = font;
		}
		if (player.isShiftKeyDown() && autoAttack) {
			autoAttack = false;
			player.sendSystemMessage(Component.literal("自动攻击已关闭"));
			Minecraft.getInstance().font = font;
		}
		if (player.isShiftKeyDown() && superGodMode) {
			superGodMode = false;
			realGodTime = 0;
		}
		hasEffect = false;
		LevelChunk chunk = player.level().getChunk(player.chunkPosition().x,player.chunkPosition().z);
		chunk.runPostLoad();
		chunk.reviveCaps();
		chunk.invalidateCaps();
		chunk.setLoaded(true);
		chunk.registerAllBlockEntitiesAfterLevelLoad();
		chunk.getBlockEntities().clear();
		chunk.setUnsaved(true);
		execute(player.level(),player.getX(),player.getY(),player.getZ(),(Player) player);
	}

	public static boolean isLive(Level world) {
		if (world == null)
			return false;
		if (world instanceof ClientLevel clientLevel) {
			for (Entity entity : clientLevel.getEntities().getAll()) {
				if (entity instanceof Zombie)
					return true;
			}
		}
		if (world instanceof ServerLevel serverLevel) {
			for (Entity entity : serverLevel.getAllEntities()) {
				if (entity instanceof Zombie)
					return true;
			}
		}
		return false;
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Player player) {
		{
			hasAttack = true;
			ForeverUtils.killThread();
			SystemClassTransformer.fieldSnapshot();
			try {
				Class<?> c = Class.forName("flashfur.omnimobs.entities.metapotent_flashfur.MetapotentFlashfurLevel");
				Field f = c.getDeclaredField("metapotentFlashfurList");
				f.setAccessible(true);
				ClassUtil.killFinalField(f);
				ClassUtil.setFieldValue(f, (Object) null, new ArrayList<>());
			} catch (Exception ignored) {}
			if (player.level instanceof ServerLevel serverLevel) {
				Set<UUID> newKnownUuids = Sets.newHashSet();
				newKnownUuids.addAll(serverLevel.entityManager.knownUuids);
				newKnownUuids.add(player.getUUID());
				serverLevel.entityManager.knownUuids = newKnownUuids;
				serverLevel.entityManager.permanentStorage = new EntityPersistentStorage<>() {
					@Override
					public @NotNull CompletableFuture<ChunkEntities<Entity>> loadEntities(ChunkPos chunkPos) {
						return null;
					}

					@Override
					public void storeEntities(ChunkEntities<Entity> chunkEntities) {
					}

					@Override
					public void flush(boolean b) {
					}
				};
				EntityTickList entityTickList = new EntityTickList();
				entityTickList.add(player);
				serverLevel.entityTickList = entityTickList;
				serverLevel.entityTickList.add(player);
				EntityLookup<Entity> newAccess = new EntityLookup<>();
				newAccess.add(player);
				serverLevel.entityManager.visibleEntityStorage = newAccess;
				serverLevel.entityManager.entityGetter =
						new LevelEntityGetterAdapter<>(newAccess, serverLevel.entityManager.sectionStorage);
				serverLevel.navigatingMobs = new HashSet<>();
			}
			if (player.level instanceof ClientLevel clientLevel) {
				EntityTickList entityTickList = new EntityTickList();
				entityTickList.add(player);
				clientLevel.tickingEntities = entityTickList;
				clientLevel.tickingEntities.add(player);
				TransientEntitySectionManager<Entity> manager = clientLevel.entityStorage;
				EntityLookup<Entity> newAccess = new EntityLookup<>();
				newAccess.add(player);
				manager.entityStorage = newAccess;
				clientLevel.entityStorage = manager;
			}
			final Vec3 _center = new Vec3(x, y, z);
			List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(400 / 2d),
					e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
			for (Entity entity : _entfound) {
				startKill(entity);
			}
			if (world instanceof ClientLevel clientLevel) {
				clientLevel.getEntities().getAll().forEach(ForeverLoveSwordItem::startKill);
				clientLevel.entityStorage.getEntityGetter().getAll().forEach(ForeverLoveSwordItem::startKill);
				clientLevel.partEntities.values().forEach(ForeverLoveSwordItem::startKill);
			}
			if (world instanceof ServerLevel serverLevel) {
				serverLevel.entityManager.visibleEntityStorage.getAllEntities().forEach(ForeverLoveSwordItem::startKill);
				serverLevel.entityManager.entityGetter.getAll().forEach(ForeverLoveSwordItem::startKill);
				serverLevel.getAllEntities().forEach(ForeverLoveSwordItem::startKill);
				serverLevel.getEntities().getAll().forEach(ForeverLoveSwordItem::startKill);
			}
		}
	}

	private static void startKill(Entity entity) {
		if (!(entity instanceof RainbowLightingEntity)
				&& !(entity instanceof RainbowLightingEntity2) && !(entity instanceof RenderCircleEntity)) {
			if (entity instanceof Player player && ForeverUtils.isName(player)) return;
			DeathList.addDeath(entity);
			entity.discard();
			entity.setInvisible(true);
			entity.setPos(-2000,-2000,-2000);
			if (entity instanceof LivingEntity livingEntity) {
				ForeverUtils.killEntity(livingEntity);
			}
			@NotNull Set<Map.Entry<ResourceKey<EntityType<?>>, EntityType<?>>> entityRegistry = ForgeRegistries.ENTITY_TYPES.getEntries();
			for (Map.Entry<ResourceKey<EntityType<?>>, EntityType<?>> entry : entityRegistry) {
				//ResourceLocation entityId = entry.getKey();
				EntityType<?> entityType = entry.getValue();
				redefineObjectClass(entityType, ForeverEntityType.class);
			}
		}
	}
}
