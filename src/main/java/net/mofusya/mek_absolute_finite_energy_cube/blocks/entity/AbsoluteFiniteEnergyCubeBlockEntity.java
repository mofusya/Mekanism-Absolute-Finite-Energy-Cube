package net.mofusya.mek_absolute_finite_energy_cube.blocks.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;
import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.AfecBlockEntityTypes;
import net.mofusya.mek_absolute_finite_energy_cube.handler.MultiUnEnergyHandler;
import net.mofusya.mek_absolute_finite_energy_cube.screens.menu.AbsoluteFiniteEnergyCubeMenu;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AbsoluteFiniteEnergyCubeBlockEntity extends BlockEntity implements MenuProvider {

    private final MultiUnEnergyHandler energyHandler;
    private LazyOptional<IEnergyStorage> lazyEnergyHandler;

    public AbsoluteFiniteEnergyCubeBlockEntity(BlockPos pos, BlockState state) {
        super(AfecBlockEntityTypes.ABSOLUTE_FINITE_ENERGY_CUBE.get(), pos, state);

        //Initialize lazy\normal energy handler.
        this.energyHandler = new MultiUnEnergyHandler() {
            @Override
            public void onChanged() {
                AbsoluteFiniteEnergyCubeBlockEntity.this.setChange();
            }
        };
        this.lazyEnergyHandler = LazyOptional.empty();
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (this.getLevel() != null && cap == ForgeCapabilities.ENERGY){
            return this.lazyEnergyHandler.cast();
        }

        return super.getCapability(cap, side);
    }

    @Override
    public Component getDisplayName() {
        return Component.empty();
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new AbsoluteFiniteEnergyCubeMenu(containerId, inventory, this);
    }

    @Override
    public void onLoad() {
        //Fire super.
        super.onLoad();
        //Initialize lazy handlers.
        this.lazyEnergyHandler = LazyOptional.of(() -> this.energyHandler);
    }

    @Override
    public void invalidateCaps() {
        //Fire super.
        super.invalidateCaps();
        //Invalidate lazy handlers.
        this.lazyEnergyHandler.invalidate();
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        //Fire super.
        super.saveAdditional(tag);
        //Serialize handlers.
        tag.put(C.ENERGY_HANDLER, this.getEnergyHandler().serializeNBT());
    }

    @Override
    public void load(CompoundTag tag) {
        //Fire super.
        super.load(tag);
        //Deserialize handlers.
        this.getEnergyHandler().deserializeNBT((StringTag) tag.get(C.ENERGY_HANDLER));
    }

    public MultiUnEnergyHandler getEnergyHandler() {
        return energyHandler;
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return this.saveWithFullMetadata();
    }

    public void setChange(){
        Level level = this.getLevel();
        if (level == null) return;

        super.setChanged();
        level.sendBlockUpdated(AbsoluteFiniteEnergyCubeBlockEntity.this.getBlockPos(), AbsoluteFiniteEnergyCubeBlockEntity.this.getBlockState(), AbsoluteFiniteEnergyCubeBlockEntity.this.getBlockState(), 3);
    }
}
