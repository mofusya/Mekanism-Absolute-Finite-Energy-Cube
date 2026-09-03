package net.mofusya.mek_absolute_finite_energy_cube.jade;

import net.mofusya.mek_absolute_finite_energy_cube.blocks.block.AbsoluteFiniteEnergyCubeBlock;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.entity.AbsoluteFiniteEnergyCubeBlockEntity;
import net.mofusya.mek_absolute_finite_energy_cube.jade.provider.AbsoluteFiniteEnergyCubeBlockProvider;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class JadeAbsoluteFiniteEnergyCubePlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
        IWailaPlugin.super.register(registration);

        registration.registerBlockDataProvider(AbsoluteFiniteEnergyCubeBlockProvider.INSTANCE, AbsoluteFiniteEnergyCubeBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        IWailaPlugin.super.registerClient(registration);

        registration.registerBlockComponent(AbsoluteFiniteEnergyCubeBlockProvider.INSTANCE, AbsoluteFiniteEnergyCubeBlock.class);
    }
}
