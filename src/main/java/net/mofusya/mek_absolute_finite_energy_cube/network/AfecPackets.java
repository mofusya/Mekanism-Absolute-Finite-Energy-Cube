package net.mofusya.mek_absolute_finite_energy_cube.network;

import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.entity.AbsoluteFiniteEnergyCubeBlockEntity;
import net.mofusya.mek_absolute_finite_energy_cube.network.packet.OnButtonPressPacket;
import net.mofusya.ornatelib.registries.network.PacketRegister;

public class AfecPackets {

    public static final PacketRegister PACKET_REGISTER = new PacketRegister(C.MOD_ID);

    public static final OnButtonPressPacket AFEC_BUTTON_PACKET = PACKET_REGISTER.register(new OnButtonPressPacket("afec_button_packet", (type, player, pos) -> {
        if (player.level().getBlockEntity(pos) instanceof AbsoluteFiniteEnergyCubeBlockEntity blockEntity) {
            var energyHolder = blockEntity.getEnergyHandler().getEnergyHolders().get(type);
            if (energyHolder.canExtract() && energyHolder.canInsert()){
                energyHolder.canExtract(false);
                energyHolder.canInsert(false);
            } else if (energyHolder.canExtract()){
                energyHolder.canExtract(true);
                energyHolder.canInsert(true);
            } else if (energyHolder.canInsert()) {
                energyHolder.canExtract(true);
                energyHolder.canInsert(false);
            } else {
                energyHolder.canInsert(true);
            }
        }
    }));
}
