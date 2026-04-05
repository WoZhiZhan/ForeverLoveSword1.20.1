package net.wzz.forever_love_sword.mc;

import com.google.common.collect.ImmutableSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.network.PlayMessages;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;
import java.util.stream.Stream;

public class ForeverEntityType extends EntityType {
    public ForeverEntityType(EntityFactory p_273268_, MobCategory p_272918_, boolean p_273417_, boolean p_273389_, boolean p_273556_, boolean p_272654_, ImmutableSet p_273631_, EntityDimensions p_272946_, int p_272895_, int p_273451_, FeatureFlagSet p_273518_) {
        super(p_273268_, p_272918_, p_273417_, p_273389_, p_273556_, p_272654_, p_273631_, p_272946_, p_272895_, p_273451_, p_273518_);
    }

    @Override
    public Stream<TagKey<EntityType<?>>> getTags() {
        return null;
    }

    @Override
    public boolean is(TagKey p_204040_) {
        return false;
    }

    @Override
    public float getHeight() {
        return 0;
    }

    @Override
    public float getWidth() {
        return 0;
    }

    @Nullable
    @Override
    public Entity tryCast(Entity p_147042_) {
        return null;
    }

    @Override
    public String toShortString() {
        return "null";
    }

    @Override
    public String toString() {
        return "null";
    }

    @Override
    public String getDescriptionId() {
        return "null";
    }

    @Override
    public Component getDescription() {
        return Component.literal("null");
    }

    @Nullable
    @Override
    public Entity spawn(ServerLevel p_262634_, BlockPos p_262707_, MobSpawnType p_262597_) {
        return null;
    }

    @Nullable
    @Override
    public Entity create(Level p_20616_) {
        return null;
    }

    @Nullable
    @Override
    public Entity spawn(ServerLevel p_20593_, @Nullable ItemStack p_20594_, @Nullable Player p_20595_, BlockPos p_20596_, MobSpawnType p_20597_, boolean p_20598_, boolean p_20599_) {
        return null;
    }

    @Override
    public boolean canSerialize() {
        return false;
    }

    @Override
    public boolean canSummon() {
        return false;
    }

    @Override
    public boolean canSpawnFarFromPlayer() {
        return false;
    }

    @Nullable
    @Override
    public Entity create(ServerLevel p_262637_, @Nullable CompoundTag p_262687_, @Nullable Consumer p_262629_, BlockPos p_262595_, MobSpawnType p_262666_, boolean p_262685_, boolean p_262588_) {
        return null;
    }

    @Nullable
    @Override
    public Entity spawn(ServerLevel p_262704_, @Nullable CompoundTag p_262603_, @Nullable Consumer p_262621_, BlockPos p_262672_, MobSpawnType p_262644_, boolean p_262690_, boolean p_262590_) {
        return null;
    }

    @Override
    public Entity customClientSpawn(PlayMessages.SpawnEntity packet, Level world) {
        return null;
    }

    @Override
    public Class<? extends Entity> getBaseClass() {
        return null;
    }
}
