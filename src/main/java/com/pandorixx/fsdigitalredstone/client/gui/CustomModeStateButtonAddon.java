package com.pandorixx.fsdigitalredstone.client.gui;

import com.hrznstudio.titanium.api.client.AssetTypes;
import com.hrznstudio.titanium.client.screen.addon.StateButtonAddon;
import com.hrznstudio.titanium.client.screen.addon.StateButtonInfo;
import com.hrznstudio.titanium.client.screen.asset.IAssetProvider;
import com.hrznstudio.titanium.component.button.ButtonComponent;
import com.pandorixx.fsdigitalredstone.api.CustomRedstoneMode;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.Supplier;
import java.util.List;

public class CustomModeStateButtonAddon extends StateButtonAddon {
    private final Supplier<CustomRedstoneMode> modeSupplier;
    private final Supplier<Boolean> visibleSupplier;

    public CustomModeStateButtonAddon(ButtonComponent button, Supplier<CustomRedstoneMode> modeSupplier, Supplier<Boolean> visibleSupplier) {
        super(
                button,
                new StateButtonInfo(0, AssetTypes.BUTTON_REDSTONE_IGNORED, "tooltip.fsdigitalredstone.mode.standard"),
                new StateButtonInfo(1, AssetTypes.BUTTON_REDSTONE_REDSTONE, "tooltip.fsdigitalredstone.mode.digital")
        );
        this.modeSupplier = modeSupplier;
        this.visibleSupplier = visibleSupplier;
    }

    @Override
    public int getState() {
        return modeSupplier.get() == CustomRedstoneMode.DIGITAL ? 1 : 0;
    }

    @Override
    public void drawBackgroundLayer(GuiGraphics guiGraphics, Screen screen, IAssetProvider assetProvider, int guiLeft, int guiTop, int mouseX, int mouseY, float partialTicks) {
        // Keep rendering and interaction fully disabled when no redstone upgrade is present.
        if (!visibleSupplier.get()) return;
        super.drawBackgroundLayer(guiGraphics, screen, assetProvider, guiLeft, guiTop, mouseX, mouseY, partialTicks);
    }

    @Override
    public void drawForegroundLayer(GuiGraphics guiGraphics, Screen screen, IAssetProvider assetProvider, int guiLeft, int guiTop, int mouseX, int mouseY, float partialTicks) {
        if (!visibleSupplier.get()) return;
        super.drawForegroundLayer(guiGraphics, screen, assetProvider, guiLeft, guiTop, mouseX, mouseY, partialTicks);
    }

    @Override
    public List<Component> getTooltipLines() {
        if (!visibleSupplier.get()) return List.of();
        return super.getTooltipLines();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!visibleSupplier.get()) return false;
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
