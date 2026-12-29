package xyz.amymialee.piercingpaxels.items.upgrades;

import dev.architectury.platform.Platform;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;

import java.util.List;

public abstract class UtilityUpgradeItem extends Item {
    public UtilityUpgradeItem(Settings settings) {
        super(settings);
    }

    public ActionResult usedOnBlock(ItemUsageContext context) {
        return this.getToolExample().useOnBlock(context);
    }

    public abstract Item getToolExample();

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        if (Platform.isNeoForge()) {
            tooltip.add(Text.translatable("piercingpaxels.neoforge"));
        }
        super.appendTooltip(stack, context, tooltip, type);
    }
}