package net.mofusya.mek_absolute_finite_energy_cube.screens.menu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.AfecBlocks;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.entity.AbsoluteFiniteEnergyCubeBlockEntity;
import net.mofusya.mek_absolute_finite_energy_cube.screens.AfecMenuTypes;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class AbsoluteFiniteEnergyCubeMenu extends AbstractContainerMenu {

    private static final int SLOT_COUNT = 0;

    public final AbsoluteFiniteEnergyCubeBlockEntity blockEntity;
    protected final Level level;

    private final int ownSlotCount;

    public AbsoluteFiniteEnergyCubeMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId, inventory, inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public AbsoluteFiniteEnergyCubeMenu(int containerId, Inventory inventory, BlockEntity blockEntity) {
        //Fire super.
        super(AfecMenuTypes.ABSOLUTE_FINITE_ENERGY_CUBE.get(), containerId);
        //Check container size.
        checkContainerSize(inventory, SLOT_COUNT);

        this.blockEntity = (AbsoluteFiniteEnergyCubeBlockEntity) blockEntity;
        this.level = inventory.player.level();
        this.ownSlotCount = SLOT_COUNT;

        this.addPlayerInventorySlots(inventory);
    }

    /*
     * BluSunrize
     * Copyright (c) 2023
     *
     * These codes, quickMoveStack, moveItemStackToWithMayPlace, moveItemStackToWithMayPlace, MoveItemsFunc is licensed under "Blu's License of Common Sense"
     * https://github.com/BluSunrize/ImmersiveEngineering/blob/1.20.1/LICENSE
     */
    @Override
    public @NotNull ItemStack quickMoveStack(Player player, int slot) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slotObject = this.slots.get(slot);
        if (slotObject.hasItem()) {
            ItemStack itemstack1 = slotObject.getItem();
            itemstack = itemstack1.copy();
            if (slot < ownSlotCount) {
                if (!this.moveItemStackTo(itemstack1, ownSlotCount, this.slots.size(), true))
                    return ItemStack.EMPTY;
            } else if (!this.moveItemStackToWithMayPlace(itemstack1, 0, ownSlotCount))
                return ItemStack.EMPTY;

            if (itemstack1.isEmpty())
                slotObject.set(ItemStack.EMPTY);
            else
                slotObject.setChanged();
        }

        return itemstack;
    }

    protected boolean moveItemStackToWithMayPlace(ItemStack pStack, int pStartIndex, int pEndIndex) {
        return moveItemStackToWithMayPlace(slots, this::moveItemStackTo, pStack, pStartIndex, pEndIndex);
    }

    public static boolean moveItemStackToWithMayPlace(List<Slot> slots, MoveItemsFunc move, ItemStack pStack, int pStartIndex, int pEndIndex) {
        boolean inAllowedRange = true;
        int allowedStart = pStartIndex;
        for (int i = pStartIndex; i < pEndIndex; i++) {
            boolean mayplace = slots.get(i).mayPlace(pStack);
            if (inAllowedRange && !mayplace) {
                if (move.moveItemStackTo(pStack, allowedStart, i, false))
                    return true;
                inAllowedRange = false;
            } else if (!inAllowedRange && mayplace) {
                allowedStart = i;
                inAllowedRange = true;
            }
        }
        return inAllowedRange && move.moveItemStackTo(pStack, allowedStart, pEndIndex, false);
    }

    public interface MoveItemsFunc {
        boolean moveItemStackTo(ItemStack var1, int var2, int var3, boolean var4);
    }

    /* ---- */

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(this.level, this.blockEntity.getBlockPos()), player, AfecBlocks.ABSOLUTE_FINITE_ENERGY_CUBE.get());
    }

    private void addPlayerInventorySlots(Inventory inventory) {
        //Add player inventory slots.
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                //Add slot.
                this.addSlot(new Slot(inventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        //Add player hotbar slots.
        for (int column = 0; column < 9; column++) {
            //Add slot.
            this.addSlot(new Slot(inventory, column, 8 + column * 18, 142));
        }
    }
}
