package net.wzz.forever_love_sword.mc;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.wzz.forever_love_sword.list.DeathList;

import java.util.function.Supplier;

public class ForeverClientLevel extends ClientLevel {
    public ForeverClientLevel(ClientPacketListener p_205505_, ClientLevelData p_205506_, ResourceKey<Level> p_205507_, Holder<DimensionType> p_205508_, int p_205509_, int p_205510_, Supplier<ProfilerFiller> p_205511_, LevelRenderer p_205512_, boolean p_205513_, long p_205514_) {
        super(p_205505_, p_205506_, p_205507_, p_205508_, p_205509_, p_205510_, p_205511_, p_205512_, p_205513_, p_205514_);
    }

    @Override
    protected void tickBlockEntities() {
//        super.tickBlockEntities();
    }

    @Override
    public boolean addFreshEntity(Entity p_46964_) {
        if (DeathList.isDeath(p_46964_))
            return false;
        return super.addFreshEntity(p_46964_);
    }
}
