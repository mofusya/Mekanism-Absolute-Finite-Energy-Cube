package net.mofusya.mek_absolute_finite_energy_cube.blocks;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.RegistryObject;
import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.entity.AbsoluteFiniteEnergyCubeBlockEntity;
import net.mofusya.ornatelib.registries.OrnateBlockEntityTypeRegister;

public class AfecBlockEntityTypes {
    public static final OrnateBlockEntityTypeRegister BLOCK_ENTITY_TYPES = new OrnateBlockEntityTypeRegister(C.MOD_ID);

    public static final RegistryObject<BlockEntityType<AbsoluteFiniteEnergyCubeBlockEntity>> ABSOLUTE_FINITE_ENERGY_CUBE = BLOCK_ENTITY_TYPES.register("absolute_finite_energy_cube", () ->
            BlockEntityType.Builder.of(AbsoluteFiniteEnergyCubeBlockEntity::new, AfecBlocks.ABSOLUTE_FINITE_ENERGY_CUBE.get()).build(null));
}
