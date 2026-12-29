package xyz.amymialee.piercingpaxels.items.upgrades;

import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;

public abstract class UtilityUpgradeItem extends Item {
    public UtilityUpgradeItem(Settings settings) {
        super(settings);
    }

    public ActionResult usedOnBlock(ItemUsageContext context) {
        return this.getToolExample().useOnBlock(context);
    }

    public abstract Item getToolExample();
}