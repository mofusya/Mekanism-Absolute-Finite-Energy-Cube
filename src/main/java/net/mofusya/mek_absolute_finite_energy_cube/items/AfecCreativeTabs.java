package net.mofusya.mek_absolute_finite_energy_cube.items;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.RegistryObject;
import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.AfecBlocks;
import net.mofusya.ornatelib.registries.OrnateCreativeTabRegister;
import net.mofusya.ornatelib.util.ItemHelpers;

public class AfecCreativeTabs {

    public static final OrnateCreativeTabRegister CREATIVE_TABS = new OrnateCreativeTabRegister(C.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN = CREATIVE_TABS.register("main", Component.translatable("title.mek_absolute_finite_energy_cube"), () -> new ItemStack(AfecBlocks.ABSOLUTE_FINITE_ENERGY_CUBE.get()), (parameters, output) -> {
        output.acceptAll(ItemHelpers.blockRegistries2ItemStacks(AfecBlocks.BLOCKS.getBlocks()));
    });
}
