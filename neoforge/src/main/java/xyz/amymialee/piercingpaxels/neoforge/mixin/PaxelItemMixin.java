package xyz.amymialee.piercingpaxels.neoforge.mixin;

import com.google.common.collect.Sets;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import xyz.amymialee.piercingpaxels.PiercingPaxels;
import xyz.amymialee.piercingpaxels.items.PaxelItem;
import xyz.amymialee.piercingpaxels.items.upgrades.DurabilityUpgradeItem;
import xyz.amymialee.piercingpaxels.util.PaxelSlot;

import java.util.Set;
import java.util.function.Consumer;

@Mixin(value = PaxelItem.class, remap = false)
public class PaxelItemMixin extends Item {
	@Unique
	private static final Set<ItemAbility> DEFAULT_ITEM_ABILITIES = Sets.newIdentityHashSet();
	static {
		DEFAULT_ITEM_ABILITIES.add(ItemAbilities.AXE_DIG);
		DEFAULT_ITEM_ABILITIES.add(ItemAbilities.HOE_DIG);
		DEFAULT_ITEM_ABILITIES.add(ItemAbilities.PICKAXE_DIG);
		DEFAULT_ITEM_ABILITIES.add(ItemAbilities.SHOVEL_DIG);
		DEFAULT_ITEM_ABILITIES.add(ItemAbilities.SWORD_DIG);
	}

	public PaxelItemMixin(Settings settings) {
		super(settings);
		throw new AssertionError();
	}

	@Override
	public boolean canPerformAction(ItemStack stack, ItemAbility itemAbility) {
		if (DEFAULT_ITEM_ABILITIES.contains(itemAbility)) {
			return true;
		}

		ItemStack upgrade = PaxelItem.getUpgrade(stack, PaxelSlot.UTILITY);
		if (upgrade.isOf(PiercingPaxels.USAGE_AXE.get())) {
			return ItemAbilities.DEFAULT_AXE_ACTIONS.contains(itemAbility);
		}
		if (upgrade.isOf(PiercingPaxels.USAGE_HOE.get())) {
			return ItemAbilities.DEFAULT_HOE_ACTIONS.contains(itemAbility);
		}
		if (upgrade.isOf(PiercingPaxels.USAGE_SHOVEL.get())) {
			return ItemAbilities.DEFAULT_SHOVEL_ACTIONS.contains(itemAbility);
		}

		return super.canPerformAction(stack, itemAbility);
	}

	@Override
	public <T extends LivingEntity> int damageItem(ItemStack stack, int amount, @Nullable T entity, Consumer<Item> onBroken) {
		ItemStack upgrade = DurabilityUpgradeItem.getUpgrade(stack);
		if (!upgrade.isEmpty()) {
			return super.damageItem(stack, ((DurabilityUpgradeItem) upgrade.getItem()).getDurabilityCost(upgrade, stack, amount), entity, onBroken);
		} else {
			return super.damageItem(stack, amount, entity, onBroken);
		}
	}
}
