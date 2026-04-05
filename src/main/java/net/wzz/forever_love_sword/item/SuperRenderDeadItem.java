
package net.wzz.forever_love_sword.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.wzz.forever_love_sword.util.RenderUtil;

public class SuperRenderDeadItem extends TieredItem {
	public static boolean render;
	public SuperRenderDeadItem() {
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

			public Ingredient getRepairIngredient() {
				return Ingredient.of();
			}
		}, new Properties());
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		if (render) {
			RenderUtil.renderImage("death.png");
		}
		return true;
	}

	@Override
	public void inventoryTick(ItemStack p_41404_, Level p_41405_, Entity p_41406_, int p_41407_, boolean p_41408_) {
		super.inventoryTick(p_41404_, p_41405_, p_41406_, p_41407_, p_41408_);
		render = true;
	}

	@Override
	public boolean onEntitySwing(ItemStack stack, LivingEntity entity) {
		render = true;
		return super.onEntitySwing(stack, entity);
	}

	@Override
	public Component getName(ItemStack p_41458_) {
		return Component.literal("超级渲染死亡物品");
	}
}
