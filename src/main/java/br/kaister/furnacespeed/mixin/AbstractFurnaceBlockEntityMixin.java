package br.kaister.furnacespeed.mixin;

import br.kaister.furnacespeed.FurnaceSpeedReforged;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class AbstractFurnaceBlockEntityMixin {

    @Unique
    private static boolean furnacespeedreforged$running;

    @Inject(method = "serverTick", at = @At("HEAD"), cancellable = true)
    private static void furnacespeedreforged$accelerateFurnace(
            Level level,
            BlockPos pos,
            BlockState state,
            AbstractFurnaceBlockEntity furnace,
            CallbackInfo ci
    ) {
        if (furnacespeedreforged$running) {
            return;
        }

        int speed = FurnaceSpeedReforged.getFurnaceSpeed(level.getGameRules());

        if (speed <= 1) {
            return;
        }

        /*
         * Never treat the target furnace as an instance of this mixin class.
         * Mixin classes are transformation templates, not runtime types.
         */
        furnacespeedreforged$running = true;

        try {
            for (int i = 0; i < speed; i++) {
                ItemStack input = furnace.getItem(0);

                if (input.isEmpty()) {
                    break;
                }

                ItemStack fuel = furnace.getItem(1);
                BlockState currentState = level.getBlockState(pos);

                boolean lit =
                        currentState.hasProperty(BlockStateProperties.LIT)
                                && currentState.getValue(BlockStateProperties.LIT);

                /*
                 * If the furnace is no longer burning and there is no fuel
                 * available, another accelerated tick cannot make progress.
                 */
                if (!lit && fuel.isEmpty()) {
                    break;
                }

                AbstractFurnaceBlockEntity.serverTick(
                        level,
                        pos,
                        currentState,
                        furnace
                );
            }
        } finally {
            furnacespeedreforged$running = false;
        }

        ci.cancel();
    }
}