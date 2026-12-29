package xyz.amymialee.piercingpaxels.fabric;

import dev.architectury.registry.client.gui.ClientTooltipComponentRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import xyz.amymialee.piercingpaxels.PiercingPaxels;
import xyz.amymialee.piercingpaxels.screens.PaxelScreen;
import xyz.amymialee.piercingpaxels.util.PaxelTooltipComponent;
import xyz.amymialee.piercingpaxels.util.PaxelTooltipData;

public class PiercingPaxelsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTooltipComponentRegistry.register(PaxelTooltipData.class, PaxelTooltipComponent::new);
        HandledScreens.register(PiercingPaxels.PAXEL_SCREEN_HANDLER.get(), PaxelScreen::new);
    }
}