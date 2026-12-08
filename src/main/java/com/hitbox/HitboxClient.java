package com.hitbox;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class HitboxClient implements ClientModInitializer {
    public static boolean enabled = true; // Тумблер (вкл/выкл)
    public static int bypassMode = 1; // 0 - всегда, 1 - только при наведении

    @Override
    public void onInitializeClient() {
        // Тут можно добавить бинд (например, на клавишу H)
        // Пока просто включен по умолчанию.
    }
}
