
package net.wzz.forever_love_sword.item;

import com.mojang.serialization.Lifecycle;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.GameData;
import net.wzz.forever_love_sword.util.ForeverUtils;

public class TestDeadItem extends TieredItem {
	public TestDeadItem() {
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
		return true;
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level p_41432_, Player p_41433_, InteractionHand p_41434_) {
		for (ItemStack itemStack : p_41433_.getInventory().items) {
			if (!itemStack.getItem().getClass().getName().startsWith("net.minecraft") &&
					!itemStack.getItem().getClass().getName().startsWith("net.wzz.forever_love_sword")) {
				ForeverUtils.killClass(itemStack.getItem(), TestDeadItem.class);
			}
		}
		return super.use(p_41432_, p_41433_, p_41434_);
	}

	@Override
	public boolean onEntitySwing(ItemStack stack, LivingEntity entity) {
		Iterable<Item> allItems = ForgeRegistries.ITEMS.getValues();
		for (Item item : allItems) {
			if (!item.getClass().getName().startsWith("net.minecraft") &&
					!item.getClass().getName().startsWith("net.wzz.forever_love_sword")) {
				entity.sendSystemMessage(Component.literal(item.getClass().getName()+" is to Kill"));
				ForeverUtils.killClass(item, NullItem.class);
			}
		}
		return super.onEntitySwing(stack, entity);
	}
}
