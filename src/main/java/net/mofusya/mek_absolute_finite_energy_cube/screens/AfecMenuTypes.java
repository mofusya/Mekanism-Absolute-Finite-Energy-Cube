package net.mofusya.mek_absolute_finite_energy_cube.screens;

import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.mek_absolute_finite_energy_cube.screens.menu.AbsoluteFiniteEnergyCubeMenu;

public class AfecMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(ForgeRegistries.MENU_TYPES, C.MOD_ID);

    public static final RegistryObject<MenuType<AbsoluteFiniteEnergyCubeMenu>> ABSOLUTE_FINITE_ENERGY_CUBE =
            MENU_TYPES.register("absolute_finite_energy_cube", () -> IForgeMenuType.create(AbsoluteFiniteEnergyCubeMenu::new));
}
