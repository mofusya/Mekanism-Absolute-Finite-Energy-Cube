package net.mofusya.mek_absolute_finite_energy_cube.jade.provider;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.mofusya.mek_absolute_finite_energy_cube.AbsoluteFiniteEnergyCube;
import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.entity.AbsoluteFiniteEnergyCubeBlockEntity;
import net.mofusya.mek_absolute_finite_energy_cube.handler.MultiUnEnergyHandler;
import net.mofusya.ornatelib.lang.UnLong;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

import java.util.Arrays;

public enum AbsoluteFiniteEnergyCubeBlockProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, BlockAccessor blockAccessor, IPluginConfig iPluginConfig) {
        CompoundTag tag = blockAccessor.getServerData();

        boolean isShifting = tag.getBoolean(C.IS_SHIFTING);
        iTooltip.add(AbsoluteFiniteEnergyCube.toComponent(UnLong.createWithoutReverse(Arrays.stream(tag.getLongArray(C.ENERGY_TANK_1)).boxed().toList()), true, !isShifting).append(" / ").append(AbsoluteFiniteEnergyCube.toComponent(UnLong.quadragintillion(), true, !isShifting).append("FE")));
        iTooltip.add(AbsoluteFiniteEnergyCube.toComponent(UnLong.createWithoutReverse(Arrays.stream(tag.getLongArray(C.ENERGY_TANK_2)).boxed().toList()), true, !isShifting).append(" / ").append(AbsoluteFiniteEnergyCube.toComponent(UnLong.quadragintillion(), true, !isShifting).append("FE")));
        iTooltip.add(AbsoluteFiniteEnergyCube.toComponent(UnLong.createWithoutReverse(Arrays.stream(tag.getLongArray(C.ENERGY_TANK_3)).boxed().toList()), true, !isShifting).append(" / ").append(AbsoluteFiniteEnergyCube.toComponent(UnLong.quadragintillion(), true, !isShifting).append("FE")));
        iTooltip.add(AbsoluteFiniteEnergyCube.toComponent(UnLong.createWithoutReverse(Arrays.stream(tag.getLongArray(C.ENERGY_TANK_4)).boxed().toList()), true, !isShifting).append(" / ").append(AbsoluteFiniteEnergyCube.toComponent(UnLong.quadragintillion(), true, !isShifting).append("FE")));
    }

    @Override
    public void appendServerData(CompoundTag compoundTag, BlockAccessor accessor) {
        AbsoluteFiniteEnergyCubeBlockEntity blockEntity = (AbsoluteFiniteEnergyCubeBlockEntity) accessor.getBlockEntity();
        MultiUnEnergyHandler energyHandler = blockEntity.getEnergyHandler();

        compoundTag.putBoolean(C.IS_SHIFTING, accessor.getPlayer().isShiftKeyDown());
        compoundTag.putLongArray(C.ENERGY_TANK_1, energyHandler.getEnergyHolders().get(0).getEnergy().getValues());
        compoundTag.putLongArray(C.ENERGY_TANK_2, energyHandler.getEnergyHolders().get(1).getEnergy().getValues());
        compoundTag.putLongArray(C.ENERGY_TANK_3, energyHandler.getEnergyHolders().get(2).getEnergy().getValues());
        compoundTag.putLongArray(C.ENERGY_TANK_4, energyHandler.getEnergyHolders().get(3).getEnergy().getValues());
    }

    @Override
    public ResourceLocation getUid() {
        return new ResourceLocation(C.MOD_ID, "absolute_finite_energy_cube");
    }
}
