package net.mofusya.mek_absolute_finite_energy_cube.handler;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.nbt.StringTag;
import net.minecraft.util.GsonHelper;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.energy.IEnergyStorage;
import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.ornatelib.lang.UnLong;

import java.util.ArrayList;
import java.util.List;

public abstract class MultiUnEnergyHandler implements IEnergyStorage, INBTSerializable<StringTag> {

    public static final int TANK_COUNT = 4;

    private final UnLong capacity;
    private final List<EnergyTankHolder> energies;

    public MultiUnEnergyHandler() {
        this.capacity = UnLong.quadragintillion();
        this.energies = new ArrayList<>();
        for (int i = 0; i < TANK_COUNT; i++) {
            this.energies.add(new EnergyTankHolder(this::onChanged));
        }
    }

    public List<EnergyTankHolder> getEnergyHolders() {
        return new ArrayList<>(this.energies);
    }

    public UnLong getCapacity() {
        return this.capacity.copy();
    }

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        int receivedResult = 0;
        for (int i = 0; i < this.getEnergyHolders().size(); i++) {
            int received = this.receiveEnergy(i, maxReceive - receivedResult, simulate);
            receivedResult += received;
            if (receivedResult >= maxReceive) return receivedResult;
        }
        return receivedResult;
    }

    public int receiveEnergy(int index, int maxReceive, boolean simulate) {
        UnLong receive = new UnLong(maxReceive / 1000000000L, maxReceive % 1000000000L);
        if (!this.getEnergyHolders().get(index).canInsert()) return 0;
        if (receive.isGreaterThan(new UnLong(Integer.MAX_VALUE / 1000000000L, Integer.MAX_VALUE % 1000000000L)))
            receive.setTo(new UnLong(Integer.MAX_VALUE / 1000000000L, Integer.MAX_VALUE % 1000000000L));

        UnLong space = this.getCapacity().min(this.getEnergyHolders().get(index).getEnergy());
        if (receive.isGreaterThan(space)) receive.setTo(space);

        if (!simulate) {
            this.energies.get(index).getEnergy().add(receive);
            this.onChanged();
        }
        return receive.intValue();
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        int extractedResult = 0;
        for (int i = this.getEnergyHolders().size() - 1; i >= 0; i--) {
            int extracted = this.extractEnergy(i, maxExtract - extractedResult, simulate);
            extractedResult += extracted;
            if (extractedResult >= maxExtract) return maxExtract;
        }
        return extractedResult;
    }

    public int extractEnergy(int index, int maxExtract, boolean simulate) {
        UnLong extract = new UnLong(maxExtract / 1000000000L, maxExtract % 1000000000L);
        if (!this.getEnergyHolders().get(index).canExtract()) return 0;
        if (extract.isGreaterThan(new UnLong(Integer.MAX_VALUE / 1000000000L, Integer.MAX_VALUE % 1000000000L)))
            extract.setTo(new UnLong(Integer.MAX_VALUE / 1000000000L, Integer.MAX_VALUE % 1000000000L));

        UnLong stored = this.getEnergyHolders().get(index).getEnergy();
        if (extract.isGreaterThan(stored)) extract.setTo(stored);

        if (!simulate) {
            this.energies.get(index).getEnergy().min(extract);
            this.onChanged();
        }
        return extract.intValue();
    }

    @Override
    public int getEnergyStored() {
        UnLong energies = UnLong.zero();
        for (EnergyTankHolder energyHolder : this.getEnergyHolders()) {
            energies.add(energyHolder.getEnergy());
        }
        return energies.intValue();
    }

    @Override
    public int getMaxEnergyStored() {
        return Integer.MAX_VALUE;
    }

    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public boolean canReceive() {
        return true;
    }

    @Override
    public StringTag serializeNBT() {
        JsonArray energyHoldersJson = new JsonArray();
        for (EnergyTankHolder energyHolder : this.energies) {
            JsonObject energyHolderJson = new JsonObject();

            JsonArray amountValuesJson = new JsonArray();
            energyHolder.getEnergy().forEachI((value, index) -> {
                amountValuesJson.add(value);
            }, true);
            energyHolderJson.add(C.AMOUNT, amountValuesJson);

            energyHolderJson.addProperty(C.CAN_EXTRACT, energyHolder.canExtract());
            energyHolderJson.addProperty(C.CAN_INSERT, energyHolder.canInsert());

            energyHoldersJson.add(energyHolderJson);
        }
        return StringTag.valueOf(energyHoldersJson.toString());
    }

    @Override
    public void deserializeNBT(StringTag tag) {
        JsonArray energyHoldersJson = JsonParser.parseString(tag.getAsString()).getAsJsonArray();
        for (int i = 0; i < this.energies.size(); i++) {
            var energyHolder = this.energies.get(i);
            JsonObject energyHolderJson = energyHoldersJson.get(i).getAsJsonObject();

            JsonArray amountValuesJson = GsonHelper.getAsJsonArray(energyHolderJson, C.AMOUNT);
            List<Long> amountValues = amountValuesJson.asList().stream().map(JsonElement::getAsLong).toList();
            energyHolder.energy.setTo(new UnLong(amountValues));

            energyHolder.canExtract(GsonHelper.getAsBoolean(energyHolderJson, C.CAN_EXTRACT));
            energyHolder.canInsert(GsonHelper.getAsBoolean(energyHolderJson, C.CAN_INSERT));
        }
    }

    public abstract void onChanged();

    public static class EnergyTankHolder {

        private final Runnable onChanged;

        private final UnLong energy;
        private boolean canExtract;
        private boolean canInsert;

        public EnergyTankHolder(Runnable onChanged) {
            this.onChanged = onChanged;
            this.energy = UnLong.zero();
        }

        public UnLong getEnergy() {
            return energy;
        }

        public boolean canExtract() {
            return canExtract;
        }

        public void canExtract(boolean canExtract) {
            this.canExtract = canExtract;
            this.onChanged();
        }

        public boolean canInsert() {
            return canInsert;
        }

        public void canInsert(boolean canInsert) {
            this.canInsert = canInsert;
            this.onChanged();
        }

        public EnergyTankHolder copy() {
            EnergyTankHolder energyTankHolder = new EnergyTankHolder(this.onChanged);
            energyTankHolder.canExtract(this.canExtract());
            energyTankHolder.canInsert(this.canInsert());
            energyTankHolder.getEnergy().setTo(this.getEnergy());
            return energyTankHolder;
        }

        public void onChanged() {
            this.onChanged.run();
        }
    }
}
