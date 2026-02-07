package com.pandorixx.fsdigitalredstone.mixin;

import com.buuz135.functionalstorage.FunctionalStorage;
import com.buuz135.functionalstorage.block.tile.DrawerProperties;
import com.buuz135.functionalstorage.block.tile.ControllableDrawerTile;
import com.hrznstudio.titanium.block.BasicTileBlock;
import com.pandorixx.fsdigitalredstone.api.CustomRedstoneMode;
import com.pandorixx.fsdigitalredstone.api.CustomRedstoneModeAccess;
import com.pandorixx.fsdigitalredstone.client.gui.CustomModeButtonComponent;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup;


@Mixin(ControllableDrawerTile.class)
public abstract class DrawerBlockIdentityMixin implements CustomRedstoneModeAccess {
    // Persistent NBT key for the per-drawer redstone mode.
    private static final String NBT_KEY = "customRedstoneMode";

    @Unique
    private CustomRedstoneMode customRedstoneMode = CustomRedstoneMode.ANALOG;

    @Inject(method = "loadAdditional", at = @At("RETURN"))
    private void readNbtMixin(CompoundTag nbt, HolderLookup.Provider lookupProvider, CallbackInfo ci) {
        if (nbt.contains(NBT_KEY)) {
            try {
                this.customRedstoneMode = CustomRedstoneMode.valueOf(nbt.getString(NBT_KEY));
            }
            catch (IllegalArgumentException e) {
                // Fallback keeps worlds loadable if old/corrupt values exist.
                this.customRedstoneMode = CustomRedstoneMode.ANALOG;
            }
        }
    }

    @Inject(method = "saveAdditional", at = @At("RETURN"))
    private void writeNbtMixin(CompoundTag nbt, HolderLookup.Provider lookupProvider, CallbackInfo ci) {
        nbt.putString(NBT_KEY, this.customRedstoneMode.name());
    }

    @Override
    public void setCustomRedstoneMode(CustomRedstoneMode mode) {
        this.customRedstoneMode = mode;
        ((net.minecraft.world.level.block.entity.BlockEntity) (Object) this).setChanged();
    }

    @Override
    public CustomRedstoneMode getCustomRedstoneMode() {
        return this.customRedstoneMode;
    }
    
    @Inject(method = "<init>", at = @At("RETURN"))
    private void fsdigitalredstone$addModeButton(
        BasicTileBlock<?> block,
        BlockEntityType<?> type,
        BlockPos pos,
        BlockState state,
        DrawerProperties properties,
        CallbackInfo ci
    ) {
        CustomModeButtonComponent modeButton =
                new CustomModeButtonComponent(152,6,14,14, () -> this.customRedstoneMode, this::fsdigitalredstone$hasRedstoneUpgrade);

        modeButton.setPredicate((player, tag) -> {
            if(!this.fsdigitalredstone$hasRedstoneUpgrade()) return;

            CustomRedstoneMode next = this.customRedstoneMode == CustomRedstoneMode.ANALOG
                    ? CustomRedstoneMode.DIGITAL
                    : CustomRedstoneMode.ANALOG;
            this.setCustomRedstoneMode(next);
            ((com.hrznstudio.titanium.block.tile.ActiveTile<?>) (Object) this).markForUpdate();
        });
        ((com.hrznstudio.titanium.block.tile.ActiveTile<?>) (Object) this).addButton(modeButton);
    }

    @Unique
    private boolean fsdigitalredstone$hasRedstoneUpgrade() {
        ControllableDrawerTile<?> tile = (ControllableDrawerTile<?>) (Object) this;
        var upgrades = tile.getUtilityUpgrades();
        for (int i = 0; i < upgrades.getSlots(); i++) {
            var stack = upgrades.getStackInSlot(i);
            if(!stack.isEmpty() && stack.is(FunctionalStorage.REDSTONE_UPGRADE.get())) {
                return true;
            }
        }
        return false;
    }
}
