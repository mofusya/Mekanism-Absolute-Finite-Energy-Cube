package net.mofusya.mek_absolute_finite_energy_cube.screens;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.mek_absolute_finite_energy_cube.screens.screen.AbsoluteFiniteEnergyCubeScreen;

@Mod.EventBusSubscriber(modid = C.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MenuScreensConnector {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event){
        event.enqueueWork(() -> {
            MenuScreens.register(AfecMenuTypes.ABSOLUTE_FINITE_ENERGY_CUBE.get(), AbsoluteFiniteEnergyCubeScreen::new);
        });
    }
}
