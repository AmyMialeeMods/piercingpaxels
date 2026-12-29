package xyz.amymialee.piercingpaxels.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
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

    @WrapOperation(method = "damage(ILnet/minecraft/server/world/ServerWorld;Lnet/minecraft/server/network/ServerPlayerEntity;Ljava/util/function/Consumer;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;setDamage(I)V"))
    private void piercingPaxels$upgradeDamage(ItemStack stack, int amount, Operation<Void> operation) {
        ItemStack upgrade = DurabilityUpgradeItem.getUpgrade(stack);
        if (!upgrade.isEmpty()) {
            operation.call(stack, ((DurabilityUpgradeItem) upgrade.getItem()).getDurabilityCost(upgrade, stack, amount));
        } else {
            operation.call(stack, amount);
        }
    }
}