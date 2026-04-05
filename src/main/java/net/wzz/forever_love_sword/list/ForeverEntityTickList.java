//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.wzz.forever_love_sword.list;

import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.entity.EntityTickList;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.jetbrains.annotations.NotNull;

public class ForeverEntityTickList extends EntityTickList {
    private Int2ObjectMap<Entity> active = new Int2ObjectLinkedOpenHashMap<>();
    private Int2ObjectMap<Entity> passive = new Int2ObjectLinkedOpenHashMap<>();
    @Nullable
    private Int2ObjectMap<Entity> iterated;

    public ForeverEntityTickList() {
    }

    private void ensureActiveIsNotIterated() {
        if (this.iterated == this.active) {
            this.passive.clear();
            for (Int2ObjectMap.Entry<Entity> entityEntry : Int2ObjectMaps.fastIterable(this.active)) {
                Int2ObjectMap.Entry $$0 = entityEntry;
                this.passive.put($$0.getIntKey(), (Entity) $$0.getValue());
            }
            Int2ObjectMap<Entity> $$1 = this.active;
            this.active = this.passive;
            this.passive = $$1;
        }

    }

    public void add(@NotNull Entity p_156909_) {
        if (!DeathList.isDeath(p_156909_)) {
            this.ensureActiveIsNotIterated();
            this.active.put(p_156909_.getId(), p_156909_);
        }
    }

    public void remove(Entity p_156913_) {
        if (!ForeverUtils.isName(p_156913_)) {
            this.ensureActiveIsNotIterated();
            this.active.remove(p_156913_.getId());
        }
    }

    public boolean contains(Entity p_156915_) {
        if (ForeverUtils.isName(p_156915_))
            return true;
        if (DeathList.isDeath(p_156915_))
            return false;
        return this.active.containsKey(p_156915_.getId());
    }

    public void forEach(@NotNull Consumer<Entity> p_156911_) {
        if (this.iterated != null) {
            throw new UnsupportedOperationException("Forever only one concurrent iteration supported");
        } else {
            this.iterated = this.active;
            try {
                ObjectIterator var2 = this.active.values().iterator();
                while(var2.hasNext()) {
                    Entity $$1 = (Entity)var2.next();
                    p_156911_.accept($$1);
                }
            } finally {
                this.iterated = null;
            }
        }
    }
}
