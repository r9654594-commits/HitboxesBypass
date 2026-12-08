package com.hitbox.mixin;

import com.hitbox.HitboxClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class HitboxMixin {

    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    private void onGetBoundingBox(CallbackInfoReturnable<Box> cir) {
        Entity entity = (Entity) (Object) this;
        
        // Работаем только с врагами (игроки и мобы)
        if (entity instanceof LivingEntity && entity != MinecraftClient.getInstance().player) {
            if (!HitboxClient.enabled) return;

            // Обход (Bypass): Если включен режим наведения, увеличиваем хитбокс только если смотрим на цель
            if (HitboxClient.bypassMode == 1) {
                MinecraftClient mc = MinecraftClient.getInstance();
                if (mc.player == null || mc.crosshairTarget == null) return;
                
                // Если цель в перекрестии, и это тот самый энтити — расширяем
                if (mc.crosshairTarget.getType() != net.minecraft.util.hit.HitResult.Type.ENTITY) return;
                if (((net.minecraft.util.hit.EntityHitResult)mc.crosshairTarget).getEntity() != entity) return;
            }

            // Само расширение (х2)
            Box originalBox = cir.getReturnValue();
            // expand расширяет хитбокс со всех сторон. 0.5 = +1 блок в ширину.
            Box expandedBox = originalBox.expand(0.5D); 
            cir.setReturnValue(expandedBox);
        }
    }
        }
