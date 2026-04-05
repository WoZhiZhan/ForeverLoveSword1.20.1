package net.wzz.forever_love_sword.mc;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.entity.EntityInLevelCallback;
import net.wzz.forever_love_sword.util.ForeverUtils;

public interface ForeverInLevelCallback extends EntityInLevelCallback {
   ForeverInLevelCallback NULL = new ForeverInLevelCallback() {
      public void onMove() {
      }

      public void onRemove(Entity.RemovalReason p_156805_) {
      }

      @Override
      public void defence(Player player) {
         ForeverUtils.def(player);
      }
   };

   void onMove();

   void onRemove(Entity.RemovalReason p_156801_);

   void defence(Player player);
}