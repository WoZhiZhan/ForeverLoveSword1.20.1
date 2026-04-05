package net.wzz.forever_love_sword.init;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.wzz.forever_love_sword.ForeverLoveSwordMod;
import net.wzz.forever_love_sword.entity.RainbowLightingEntity;
import net.wzz.forever_love_sword.entity.RainbowLightingEntity2;
import net.wzz.forever_love_sword.entity.RenderCircleEntity;
import net.wzz.forever_love_sword.item.ForeverItemEntity;

public class EntityRegister {
    public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ForeverLoveSwordMod.MODID);
    public static final RegistryObject<EntityType<RainbowLightingEntity>> RAINBOW_LIGHTING = register("rainbow_lighting",
            EntityType.Builder.<RainbowLightingEntity>of(RainbowLightingEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RainbowLightingEntity::new)

                    .sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<RainbowLightingEntity2>> RAINBOW_LIGHTING2 = register("rainbow_lighting2",
            EntityType.Builder.<RainbowLightingEntity2>of(RainbowLightingEntity2::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RainbowLightingEntity2::new)

                    .sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<RenderCircleEntity>> RenderCircle = register("render_circle",
            EntityType.Builder.<RenderCircleEntity>of(RenderCircleEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RenderCircleEntity::new)

                    .sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<ForeverItemEntity>> FOREVER_ITEM_ENTITY = register(
            "forever_item_entity",
            EntityType.Builder.<ForeverItemEntity>of(ForeverItemEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .clientTrackingRange(32)
                    .updateInterval(20)
    );
    private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
        return REGISTRY.register(registryname, () -> entityTypeBuilder.build(registryname));
    }
}
