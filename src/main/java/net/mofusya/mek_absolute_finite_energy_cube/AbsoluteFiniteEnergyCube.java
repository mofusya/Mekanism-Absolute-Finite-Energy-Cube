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

        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
    }

    public static final List<String> SUFFIXES = suffixes();

    public static MutableComponent toComponent(UnLong unLong, boolean suffix, boolean shortType) {
        //If this is smaller or same than the Billion, return just the toString().
        if (unLong.isSmallerOrSameAs(UnLong.billion())) return Component.literal(unLong.toString());

        AtomicLong resultNum = new AtomicLong();
        AtomicLong resultFraction = new AtomicLong();
        AtomicInteger resultSuffix = new AtomicInteger(-1);
        boolean broken = unLong.forEachI((value, index) -> {
            if (value / 1_000_000 >= 1) {
                resultNum.set(value / 1_000_000);
                resultFraction.set(value % 1_000_000 / 10_000);
                if (suffix) resultSuffix.set(index * 3 + 2);
                return true;
            } else if (value / 1_000 >= 1) {
                resultNum.set(value / 1_000);
                resultFraction.set(value % 1_000 / 10);
                if (suffix) resultSuffix.set(index * 3 + 1);
                return true;
            } else if (value >= 1) {
                resultNum.set(value);
                resultFraction.set(unLong.getValue(index - 1) / 10_000_000);
                if (suffix) resultSuffix.set(index * 3);
                return true;
            }
            return false;
        }, true);
        if (!broken) return Component.literal(unLong.toString());

        return Component.literal(addComma(resultNum.toString()) + "." + addFractionExtraZero(resultFraction.get())).append(Component.translatable("number.ornatelib." + SUFFIXES.get(resultSuffix.get()) + (shortType ? ".short" : "")));
    }

    private static String addFractionExtraZero(long fraction){
        if (fraction == 0) return "0";
        if (fraction < 10) return "0" + fraction;
        return String.valueOf(fraction);
    }

    private static ArrayList<String> suffixes() {
        ArrayList<String> suffix = new ArrayList<>();
        suffix.add("");
        suffix.add("thousand");
        suffix.add("million");
        suffix.add("billion");
        suffix.add("trillion");
        suffix.add("quadrillion");
        suffix.add("quintillion");
        suffix.add("sextillion");
        suffix.add("septillion");
        suffix.add("octillion");
        suffix.add("nonillion");

        suffix.add("decillion");
        suffix.add("undecillion");
        suffix.add("duodecillion");
        suffix.add("tredecillion");
        suffix.add("quattuordecillion");
        suffix.add("quindecillion");
        suffix.add("sedecillion");
        suffix.add("septendecillion");
        suffix.add("octodecillion");
        suffix.add("novendecillion");

        suffix.add("vigintillion");
        suffix.add("unvigintillion");
        suffix.add("duovigintillion");
        suffix.add("tresvigintillion");
        suffix.add("quattuorvigintillion");
        suffix.add("quinvigintillion");
        suffix.add("sesvigintillion");
        suffix.add("septemvigintillion");
        suffix.add("octovigintillion");
        suffix.add("novemvigintillion");

        suffix.add("trigintillion");
        suffix.add("untrigintillion");
        suffix.add("duotrigintillion");
        suffix.add("trestrigintillion");
        suffix.add("quattuortrigintillion");
        suffix.add("quintrigintillion");
        suffix.add("sestrigintillion");
        suffix.add("septentrigintillion");
        suffix.add("octotrigintillion");
        suffix.add("noventrigintillion");

        suffix.add("quadragintillion");
        return suffix;
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        /*
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS)
            event.accept(EXAMPLE_BLOCK_ITEM);
         */
    }
}
