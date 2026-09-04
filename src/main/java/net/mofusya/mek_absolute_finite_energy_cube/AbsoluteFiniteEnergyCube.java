package net.mofusya.mek_absolute_finite_energy_cube;

import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.AfecBlockEntityTypes;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.AfecBlocks;
import net.mofusya.mek_absolute_finite_energy_cube.items.AfecCreativeTabs;
import net.mofusya.mek_absolute_finite_energy_cube.network.AfecPackets;
import net.mofusya.mek_absolute_finite_energy_cube.screens.AfecMenuTypes;
import net.mofusya.ornatelib.lang.UnLong;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import static net.mofusya.ornatelib.lang.UnLong.addComma;

@Mod(AbsoluteFiniteEnergyCube.MOD_ID)
public class AbsoluteFiniteEnergyCube
{
    public static final String MOD_ID = "mek_absolute_finite_energy_cube";
    private static final Logger LOGGER = LogUtils.getLogger();

    public AbsoluteFiniteEnergyCube()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        AfecBlocks.BLOCKS.register(modEventBus);
        AfecBlockEntityTypes.BLOCK_ENTITY_TYPES.register(modEventBus);
        AfecMenuTypes.MENU_TYPES.register(modEventBus);
        AfecPackets.PACKET_REGISTER.register();
        AfecCreativeTabs.CREATIVE_TABS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        /*
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS)
            event.accept(EXAMPLE_BLOCK_ITEM);
         */
    }
}
