package com.pandorixx.fsdigitalredstone.client.gui;

import com.hrznstudio.titanium.api.IFactory;
import com.hrznstudio.titanium.api.client.IScreenAddon;
import com.hrznstudio.titanium.component.button.ButtonComponent;
import com.pandorixx.fsdigitalredstone.api.CustomRedstoneMode;

import java.util.function.Supplier;
import java.util.List;

public class CustomModeButtonComponent extends ButtonComponent {
    private final Supplier<CustomRedstoneMode> modeSupplier;
    private final Supplier<Boolean> visibleSupplier;

    public CustomModeButtonComponent(int x, int y, int w, int h, Supplier<CustomRedstoneMode> modeSupplier, Supplier<Boolean> visibleSupplier) {
        super(x, y, w, h);
        this.modeSupplier = modeSupplier;
        this.visibleSupplier = visibleSupplier;
    }

    @Override
    public List<IFactory<? extends IScreenAddon>> getScreenAddons() {
        return List.of(() -> new CustomModeStateButtonAddon(this, modeSupplier, visibleSupplier));
    }
}
