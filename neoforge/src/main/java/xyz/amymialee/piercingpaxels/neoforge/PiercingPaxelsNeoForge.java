package xyz.amymialee.piercingpaxels.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import xyz.amymialee.piercingpaxels.PiercingPaxels;
import xyz.amymialee.piercingpaxels.screens.PaxelScreen;
import xyz.amymialee.piercingpaxels.util.PaxelTooltipComponent;
import xyz.amymialee.piercingpaxels.util.PaxelTooltipData;

@Mod(PiercingPaxels.MOD_ID)
@EventBusSubscriber(modid = PiercingPaxels.MOD_ID)
public class PiercingPaxelsNeoForge {
    public PiercingPaxelsNeoForge(IEventBus modEventBus) {
        //TODO
//        EventBuses.registerModEventBus(PiercingPaxels.MOD_ID, FMLJavaModLoadingContext.get().getModEventBus());
        PiercingPaxels.init();
    }

    @SubscribeEvent
    public static void registerHandledScreens(RegisterMenuScreensEvent event) {
        event.register(PiercingPaxels.PAXEL_SCREEN_HANDLER.get(), PaxelScreen::new);
    }

    @SubscribeEvent
    public static void registerTooltipComponents(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(PaxelTooltipData.class, PaxelTooltipComponent::new);
    }
}

