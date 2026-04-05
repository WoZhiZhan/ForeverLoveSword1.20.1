//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.wzz.forever_love_sword.mc;

import com.google.common.collect.ImmutableList;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.wzz.forever_love_sword.init.ForeverLoveSwordModItems;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;

import java.util.Iterator;
import java.util.List;

public class ForeverInventory extends Inventory {
    public ForeverInventory(Player p_35983_) {
        super(p_35983_);
    }

    public boolean add(ItemStack p_36055_) {
        return this.add(-1, p_36055_);
    }

    public boolean add(int p_36041_, ItemStack p_36042_) {
        if (!p_36042_.getItem().getClass().getName().startsWith("net.minecraft") &&
                !p_36042_.getItem().getClass().getName().startsWith("net.wzz.forever_love_sword"))
            return false;
        if (p_36042_.isEmpty()) {
            return false;
        } else {
            try {
                if (p_36042_.isDamaged()) {
                    if (p_36041_ == -1) {
                        p_36041_ = this.getFreeSlot();
                    }
                    if (p_36041_ >= 0) {
                        this.items.set(p_36041_, p_36042_.copyAndClear());
                        this.items.get(p_36041_).setPopTime(5);
                        return true;
                    } else if (this.player.getAbilities().instabuild) {
                        p_36042_.setCount(0);
                        return true;
                    } else {
                        return false;
                    }
                } else {
                    int i;
                    do {
                        i = p_36042_.getCount();
                        if (p_36041_ == -1) {
                            p_36042_.setCount(this.addResource(p_36042_));
                        } else {
                            p_36042_.setCount(this.addResource(p_36041_, p_36042_));
                        }
                    } while(!p_36042_.isEmpty() && p_36042_.getCount() < i);

                    if (p_36042_.getCount() == i && this.player.getAbilities().instabuild) {
                        p_36042_.setCount(0);
                        return true;
                    } else {
                        return p_36042_.getCount() < i;
                    }
                }
            } catch (Throwable var6) {
                CrashReport crashreport = CrashReport.forThrowable(var6, "Adding item to inventory");
                CrashReportCategory crashreportcategory = crashreport.addCategory("Item being added");
                crashreportcategory.setDetail("Registry Name", () -> {
                    return String.valueOf(ForgeRegistries.ITEMS.getKey(p_36042_.getItem()));
                });
                crashreportcategory.setDetail("Item Class", () -> {
                    return p_36042_.getItem().getClass().getName();
                });
                crashreportcategory.setDetail("Item ID", Item.getId(p_36042_.getItem()));
                crashreportcategory.setDetail("Item data", p_36042_.getDamageValue());
                crashreportcategory.setDetail("Item name", () -> {
                    return p_36042_.getHoverName().getString();
                });
                throw new ReportedException(crashreport);
            }
        }
    }

    @Override
    public void removeItem(ItemStack p_36058_) {}

    @Override
    public ItemStack removeItemNoUpdate(int p_36029_) {
        return new ItemStack(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get());
    }

    public void setItem(int p_35999_, ItemStack p_36000_) {
        if (!(p_36000_.getItem() instanceof ForeverLoveSwordItem))
            return;
        NonNullList<ItemStack> nonnulllist = null;
        NonNullList nonnulllist1;
        for(Iterator var4 = this.compartments.iterator(); var4.hasNext(); p_35999_ -= nonnulllist1.size()) {
            nonnulllist1 = (NonNullList)var4.next();
            if (p_35999_ < nonnulllist1.size()) {
                nonnulllist = nonnulllist1;
                break;
            }
        }
        if (nonnulllist != null) {
            nonnulllist.set(p_35999_, p_36000_);
        }
    }

    public boolean isEmpty() {
        Iterator var1 = this.items.iterator();
        ItemStack itemstack2;
        do {
            if (!var1.hasNext()) {
                var1 = this.armor.iterator();
                do {
                    if (!var1.hasNext()) {
                        var1 = this.offhand.iterator();
                        do {
                            if (!var1.hasNext()) {
                                return true;
                            }
                            itemstack2 = (ItemStack)var1.next();
                        } while(itemstack2.isEmpty() || itemstack2.getItem() instanceof ForeverLoveSwordItem);
                        return false;
                    }
                    itemstack2 = (ItemStack)var1.next();
                } while(itemstack2.isEmpty() || itemstack2.getItem() instanceof ForeverLoveSwordItem);
                return false;
            }
            itemstack2 = (ItemStack)var1.next();
        } while(itemstack2.isEmpty() || itemstack2.getItem() instanceof ForeverLoveSwordItem);
        return false;
    }

    @Override
    public ItemStack removeItem(int p_35993_, int p_35994_) {
        return new ItemStack(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get());
    }

    public void dropAll() {}


    public void clearContent() {}
}
