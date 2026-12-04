package br.kaister.furnacespeed;

import net.minecraft.world.level.GameRules;
import net.minecraftforge.fml.common.Mod;

@Mod(FurnaceSpeedReforged.MOD_ID)
public final class FurnaceSpeedReforged {
    public static final String MOD_ID = "furnacespeedreforged";
    public static final int MIN_FURNACE_SPEED = 1;
    public static final int MAX_FURNACE_SPEED = 12800;

    public static final GameRules.Key<GameRules.IntegerValue> FURNACE_SPEED = GameRules.register(
            "SetFurnaceSpeed",
            GameRules.Category.MISC,
            GameRules.IntegerValue.create(1, (server, value) -> {
                int configuredSpeed = value.get();
                int clampedSpeed = Math.max(
                        MIN_FURNACE_SPEED,
                        Math.min(MAX_FURNACE_SPEED, configuredSpeed)
                );

                if (configuredSpeed != clampedSpeed) {
                    value.set(clampedSpeed, server);
                }
            })
    );

    public FurnaceSpeedReforged() {
    }

    public static int getFurnaceSpeed(GameRules gameRules) {
        int configuredSpeed = gameRules.getInt(FURNACE_SPEED);

        return Math.max(
                MIN_FURNACE_SPEED,
                Math.min(MAX_FURNACE_SPEED, configuredSpeed)
        );
    }
}