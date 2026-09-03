package net.mofusya.mek_absolute_finite_energy_cube.screens.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.mofusya.mek_absolute_finite_energy_cube.AbsoluteFiniteEnergyCube;
import net.mofusya.mek_absolute_finite_energy_cube.C;
import net.mofusya.mek_absolute_finite_energy_cube.handler.MultiUnEnergyHandler;
import net.mofusya.mek_absolute_finite_energy_cube.network.AfecPackets;
import net.mofusya.mek_absolute_finite_energy_cube.screens.menu.AbsoluteFiniteEnergyCubeMenu;
import net.mofusya.mek_absolute_finite_energy_cube.screens.util.MouseUtil;
import net.mofusya.ornatelib.lang.UnLong;

import java.util.List;
import java.util.Optional;

public class AbsoluteFiniteEnergyCubeScreen extends AbstractContainerScreen<AbsoluteFiniteEnergyCubeMenu> {

    public AbsoluteFiniteEnergyCubeScreen(AbsoluteFiniteEnergyCubeMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        //Fire super.
        super.init();

        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        ResourceLocation empty = new ResourceLocation(C.MOD_ID, "textures/gui/empty.png");
        for (int i = 0; i < MultiUnEnergyHandler.TANK_COUNT; i++) {
            int finalI = i;
            this.addRenderableWidget(new ImageButton(x + 8 + i * 42, y + 8, 34, 70, 34, 70, 0, empty, 16, 16, pButton -> {
                AfecPackets.AFEC_BUTTON_PACKET.send2Server(finalI, this.getMenu().blockEntity.getBlockPos());
            }));
        }
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        //Fire super.
        super.renderTooltip(guiGraphics, mouseX, mouseY);

        //Get x pos and y pos.
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        //Draw the energy tooltip.
        for (int i = 0; i < this.getMenu().blockEntity.getEnergyHandler().getEnergyHolders().size(); i++) {
            if (MouseUtil.isMouseOver(mouseX, mouseY, x, y, 8 + i * 42, 8, 34, 70)) {
                var energyHolder = this.getMenu().blockEntity.getEnergyHandler().getEnergyHolders().get(i);
                UnLong amount = energyHolder.getEnergy();

                guiGraphics.renderTooltip(Minecraft.getInstance().font, List.of(
                        AbsoluteFiniteEnergyCube.toComponent(amount, true, true).append(" / ").append(AbsoluteFiniteEnergyCube.toComponent(UnLong.quadragintillion(), true, false).append("FE")).withStyle(ChatFormatting.GRAY),
                        Component.empty(),
                        Component.translatable("gui.mek_absolute_finite_energy_cube.insert").withStyle(ChatFormatting.GRAY).append(Component.literal(": ").withStyle(ChatFormatting.WHITE)).append(Component.literal(String.valueOf(energyHolder.canInsert())).withStyle(ChatFormatting.DARK_GRAY)),
                        Component.translatable("gui.mek_absolute_finite_energy_cube.extract").withStyle(ChatFormatting.GRAY).append(Component.literal(": ").withStyle(ChatFormatting.WHITE)).append(Component.literal(String.valueOf(energyHolder.canExtract())).withStyle(ChatFormatting.DARK_GRAY))
                ), Optional.empty(), mouseX, mouseY);
                break;
            }
        }
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        //Initialise render shaders.
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);

        //Get x pos and y pos.
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        //Get background texture.
        ResourceLocation background = new ResourceLocation(C.MOD_ID, "textures/gui/absolute_finite_energy_cube.png");
        RenderSystem.setShaderTexture(0, background);

        //Draw background.
        guiGraphics.blit(background, x, y, 0, 0, this.imageWidth, this.imageHeight);

        //Draw energy bars.
        for (int i = 0; i < this.getMenu().blockEntity.getEnergyHandler().getEnergyHolders().size(); i++) {
            var energyHolder = this.getMenu().blockEntity.getEnergyHandler().getEnergyHolders().get(i);
            int storedHeight = (int) (70 * energyHolder.getEnergy().simulateDivAndGetFloat(UnLong.quadragintillion()));

            guiGraphics.fillGradient(x + 8 + i * 42, y + 8 + (70 - storedHeight), x + 8 + i * 42 + 34, y + 8 + 70, 0xD000E86C, 0xD0164520);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, delta);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
