package xyz.amymialee.piercingpaxels.neoforge.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import xyz.amymialee.piercingpaxels.items.PaxelItem;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
	@Shadow public abstract Item getItem();

	@Definition(id = "i", local = @Local(type = int.class, ordinal = 1))
	@Definition(id = "getMaxDamage", method = "Lnet/minecraft/item/ItemStack;getMaxDamage()I")
	@Expression("i >= this.getMaxDamage()")
	@ModifyExpressionValue(method = "hurtAndBreak(ILnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/LivingEntity;Ljava/util/function/Consumer;)V", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
	private boolean piercingPaxels$paxelDamage(boolean original) {
		if (original && this.getItem() instanceof PaxelItem) {
			return false;
		}
		return original;
	}
}
