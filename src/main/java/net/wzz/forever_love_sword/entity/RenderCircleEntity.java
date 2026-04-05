package net.wzz.forever_love_sword.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.PlayMessages;
import net.wzz.forever_love_sword.init.EntityRegister;

public class RenderCircleEntity extends Entity {
    private LivingEntity living;
    public RenderCircleEntity(EntityType<RenderCircleEntity> p_19870_, Level p_19871_) {
        super(p_19870_, p_19871_);
    }

    public RenderCircleEntity(PlayMessages.SpawnEntity packet, Level world) {
        this(EntityRegister.RenderCircle.get(), world);
    }

    public void setLiving(LivingEntity living) {
        this.living = living;
    }

    @Override
    public void tick() {
        super.tick();
        if (living != null)
            this.setPos(living.getX(), living.getY(), living.getZ());
    }

    @Override
    public void defineSynchedData() {

    }

    @Override
    public void readAdditionalSaveData(CompoundTag compoundTag) {

    }

    @Override
    public void addAdditionalSaveData(CompoundTag compoundTag) {

    }
}
