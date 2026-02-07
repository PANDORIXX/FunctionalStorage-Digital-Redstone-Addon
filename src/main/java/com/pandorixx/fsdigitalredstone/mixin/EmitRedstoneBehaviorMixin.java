package com.pandorixx.fsdigitalredstone.mixin;

import com.buuz135.functionalstorage.block.tile.ControllableDrawerTile;
import com.pandorixx.fsdigitalredstone.api.CustomRedstoneMode;
import com.pandorixx.fsdigitalredstone.api.CustomRedstoneModeAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import com.buuz135.functionalstorage.item.component.EmitRedstoneBehavior;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EmitRedstoneBehavior.class)
public class EmitRedstoneBehaviorMixin {
    @Inject(method = "getRedstoneSignal", at = @At("RETURN"), cancellable = true)
    private void fsdigitalredstone$digitalRedstoneSignal(
            net.minecraft.world.level.Level level,
            BlockPos blockPos,
            BlockState state,
            ControllableDrawerTile<?> drawer,
            Direction direction,
            ItemStack upgradeStack,
            int upgradeSlot,
            CallbackInfoReturnable<Integer> cir
            ) {
        // Only override Functional Storage behavior when the custom mode is DIGITAL.
        if (!(drawer instanceof CustomRedstoneModeAccess access)) return;
        if (access.getCustomRedstoneMode() != CustomRedstoneMode.DIGITAL) return;

        cir.setReturnValue(cir.getReturnValue() == 15 ? 15 : 0);
    }
}
