package net.wzz.forever_love_sword.mc;

import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.stats.StatsCounter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.wzz.forever_love_sword.init.ForeverLoveSwordModItems;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ForeverLocalPlayer extends LocalPlayer {
    public ForeverLocalPlayer(Minecraft p_108621_, ClientLevel p_108622_, ClientPacketListener p_108623_, StatsCounter p_108624_, ClientRecipeBook p_108625_, boolean p_108626_, boolean p_108627_) {
        super(p_108621_, p_108622_, p_108623_, p_108624_, p_108625_, p_108626_, p_108627_);
    }

    @Override
    public void defineSynchedData() {
        super.defineSynchedData();
    }

    @Override
    public float getHealth() {
        return 20;
    }

    @Override
    public boolean hurt(DamageSource p_108662_, float p_108663_) {
        return false;
    }

    @Override
    public boolean isRemoved() {
        return false;
    }

    @Override
    public void setInvisible(boolean p_20304_) {
        super.setInvisible(false);
    }

    @Override
    public boolean isInvisible() {
        return false;
    }

    @Override
    public boolean isAlive() {
        return true;
    }

    @Override
    public void setHealth(float p_21154_) {
        super.setHealth(20);
    }

    @Override
    public void baseTick() {
        super.baseTick();
        removalReason = null;
        ForeverUtils.def(this);
    }

    @Override
    public float getMaxHealth() {
        return 20;
    }

    @Override
    public boolean isInWall() {
        return false;
    }

    @Override
    public @NotNull ItemStack getMainHandItem() {
        if (ForeverLoveSwordItem.superInventory)
            return new ItemStack(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get());
        return super.getMainHandItem();
    }

    @Override
    public void setItemInHand(InteractionHand p_21009_, ItemStack p_21010_) {
        super.setItemInHand(p_21009_, new ItemStack(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()));
    }

    @Override
    public @NotNull Inventory getInventory() {
        if (ForeverLoveSwordItem.superInventory)
            return new ForeverInventory(this);
        return super.getInventory();
    }

    @Nullable
    @Override
    public RemovalReason getRemovalReason() {
        return null;
    }

    @Override
    public void onRemovedFromWorld() {}

    @Override
    public boolean canUpdate() {
        return true;
    }

    @Override
    public boolean isNoGravity() {
        return false;
    }

    @Override
    public void die(DamageSource p_36152_) {}

    @Override
    public boolean isDeadOrDying() {
        return false;
    }

    @Override
    public void kill() {}

    @Override
    public void remove(RemovalReason p_150097_) {}

    @Override
    protected void tickDeath() {}

    @Override
    public void removePassenger(Entity p_20352_) {}

    @Override
    public void unsetRemoved() {}

    @Override
    protected void onEffectRemoved(MobEffectInstance p_21126_) {}

    @Override
    public void removeVehicle() {}

    @Override
    public void knockback(double p_147241_, double p_147242_, double p_147243_) {}

    @Override
    public void canUpdate(boolean value) {
        super.canUpdate(true);
    }

    @Override
    public void discard() {}
}
