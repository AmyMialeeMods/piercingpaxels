package xyz.amymialee.piercingpaxels.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import xyz.amymialee.piercingpaxels.items.PaxelItem;
import xyz.amymialee.piercingpaxels.items.upgrades.DurabilityUpgradeItem;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
	@Shadow public abstract Item getItem();

	@Definition(id = "i", local = @Local(type = int.class, ordinal = 1))
	@Definition(id = "getMaxDamage", method = "Lnet/minecraft/item/ItemStack;getMaxDamage()I")
	@Expression("i >= this.getMaxDamage()")
	@ModifyExpressionValue(method = "damage(ILnet/minecraft/server/world/ServerWorld;Lnet/minecraft/server/network/ServerPlayerEntity;Ljava/util/function/Consumer;)V", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
	private boolean piercingPaxels$paxelDamage(boolean original) {
		if (original && this.getItem() instanceof PaxelItem) {
			return false;
		}
		return original;
	}

	@ModifyVariable(method = "damage(ILnet/minecraft/server/world/ServerWorld;Lnet/minecraft/server/network/ServerPlayerEntity;Ljava/util/function/Consumer;)V", at = @At("HEAD"), argsOnly = true)
	private int piercingPaxels$upgradeDamage(int amount) {
		ItemStack upgrade = DurabilityUpgradeItem.getUpgrade((ItemStack) (Object) this);
		if (!upgrade.isEmpty()) {
			return ((DurabilityUpgradeItem) upgrade.getItem()).getDurabilityCost(upgrade, (ItemStack) (Object) this, amount);
		} else {
			return amount;
		}
	}
}
