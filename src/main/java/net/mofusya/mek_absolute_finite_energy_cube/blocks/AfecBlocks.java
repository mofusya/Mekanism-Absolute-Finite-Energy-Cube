package net.mofusya.mek_absolute_finite_energy_cube.blocks;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.RegistryObject;
import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.mek_absolute_finite_energy_cube.blocks.block.AbsoluteFiniteEnergyCubeBlock;
import net.mofusya.ornatelib.registries.OrnateBlockRegister;

public class AfecBlocks {
    public static final OrnateBlockRegister BLOCKS = new OrnateBlockRegister(C.MOD_ID);

    public static final RegistryObject<Block> ABSOLUTE_FINITE_ENERGY_CUBE = BLOCKS.register("absolute_finite_energy_cube", new OrnateBlockRegister.Builder()
            .blockFunc(AbsoluteFiniteEnergyCubeBlock::new)
            .blockBuild(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).noLootTable()));
}
