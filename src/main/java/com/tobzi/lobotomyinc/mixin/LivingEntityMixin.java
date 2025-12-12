package com.tobzi.lobotomyinc.mixin;

import com.tobzi.lobotomyinc.config.ModConfig;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "tickNewAi", at = @At("HEAD"))
    private void onTickNewAi(CallbackInfo ci) {
        if (!ModConfig.LOBOTOMIZE_VILLAGERS_ENABLED) {
            return;
        }

        if ((Object) this instanceof VillagerEntity villager) {
            Text customName = villager.getCustomName();

            if (customName != null && ModConfig.LOBOTOMY_NAMES.contains(customName.getString().toLowerCase())) {
                ci.cancel();
            }
        }
    }
}