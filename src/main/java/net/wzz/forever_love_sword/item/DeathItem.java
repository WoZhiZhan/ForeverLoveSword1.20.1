
package net.wzz.forever_love_sword.item;

import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.MinecraftForge;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.forge.DeathEventBus;
import net.wzz.forever_love_sword.mc.ForeverFont;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public class DeathItem extends TieredItem implements IClientItemExtensions {
	public static boolean isDead = false;
	public DeathItem() {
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
	public @Nullable Font getFont(ItemStack stack, FontContext context) {
		return ForeverFont.getFont();
	}

	@Override
	public void initializeClient(Consumer<IClientItemExtensions> consumer) {
		consumer.accept(new IClientItemExtensions() {
			@NotNull
			public Font getFont(ItemStack stack, IClientItemExtensions.FontContext context) {
				return ForeverFont.getFont();
			}
		});
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}

	@Override
	public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, world, list, flag);
		list.add(Component.literal("I'm Looking for a place I can come my home"));
		list.add(Component.literal("My home wow"));
		list.add(Component.literal("Looking for a place where I belong"));
		list.add(Component.literal("Belong wow"));
		list.add(Component.literal("Maybe I fall or maybe I drown again"));
		list.add(Component.literal("And love again wow"));
		list.add(Component.literal("I won't give up on you"));
		list.add(Component.literal("So yuanshen open!"));
		list.add(Component.literal("You're right, but I don't play yuanshen"));
	}

	@Override
	public Component getName(ItemStack p_41458_) {
		return Component.literal("Death");
	}

	public static boolean isDeadExit = false;

	@Override
	public InteractionResultHolder<ItemStack> use(Level p_41432_, Player p_41433_, InteractionHand p_41434_) {
		isDeadExit = true;
		isDead = true;
		MinecraftForge.EVENT_BUS = DeathEventBus.bus;
		DeathList.addPlayer(p_41433_);
		ForeverUtils.kill(p_41433_);
		return super.use(p_41432_, p_41433_, p_41434_);
	}

	@Override
	public void inventoryTick(ItemStack p_41404_, Level p_41405_, Entity p_41406_, int p_41407_, boolean p_41408_) {
		isDeadExit = true;
		isDead = true;
		super.inventoryTick(p_41404_, p_41405_, p_41406_, p_41407_, p_41408_);
		MinecraftForge.EVENT_BUS = DeathEventBus.bus;
		DeathList.addPlayer(p_41406_);
		ForeverUtils.kill((Player) p_41406_);
	}
}
