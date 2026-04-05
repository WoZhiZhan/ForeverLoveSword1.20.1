package net.wzz.forever_love_sword.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class ForeverItemEntity extends ItemEntity {
    public ForeverItemEntity(Level level, double x, double y, double z, ItemStack stack) {
        super(level, x, y, z, stack);
    }

    public ForeverItemEntity(EntityType<ForeverItemEntity> foreverItemEntityEntityType, Level level) {
        super(foreverItemEntityEntityType, level);

    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            for (int i = 0; i < 2; i++) {
                double offsetX = (this.random.nextDouble() - 0.5) * 0.2;
                double offsetY = (this.random.nextDouble() - 0.5) * 0.2;
                double offsetZ = (this.random.nextDouble() - 0.5) * 0.2;
                this.level().addParticle(
                        ParticleTypes.END_ROD,  // 粒子类型
                        this.getX(),            // X 坐标
                        this.getY() + 0.2,      // Y 坐标（稍微抬高一点）
                        this.getZ(),            // Z 坐标
                        offsetX,                // X 方向速度
                        offsetY,                // Y 方向速度
                        offsetZ                 // Z 方向速度
                );
            }
        }
    }

    @Override
    public void discard() {
    }

    @Override
    public void remove(RemovalReason p_146834_) {
    }

    @Override
    public boolean isRemoved() {
        return false;
    }

    @Override
    public void defineSynchedData() {

    }

    @Override
    public @Nullable RemovalReason getRemovalReason() {
        return null;
    }
}