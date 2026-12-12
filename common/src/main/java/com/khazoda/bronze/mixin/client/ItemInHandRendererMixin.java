package com.khazoda.bronze.mixin.client;

import com.khazoda.bronze.registry.MainRegistry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Item callbacks do not expose this pose stack after vanilla's active-use arm transform.
@Mixin(FirstPersonHandsAndItemsRenderer.class)
public abstract class ItemInHandRendererMixin {
  @Inject(
          method = "submitArmWithItem(Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/level/FirstPersonHandsAndItemsRenderState;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V",
          at = @At(
                  value = "INVOKE",
                  target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V",
                  ordinal = 1, // Generic active-use transform; ordinal 0 belongs to crossbows (26.4).
                  shift = At.Shift.AFTER
          )
  )
  private void bronze$applyTrowelDigTransform(PlayerRenderState playerState, FirstPersonHandsAndItemsRenderState state, float partialTicks, float xRot, InteractionHand hand, float attack, ItemStack itemStack, float inverseArmHeight, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, CallbackInfo ci) {
    if (!itemStack.is(MainRegistry.TROWEL.get())) return;
    int useDuration = hand == InteractionHand.MAIN_HAND ? state.mainHandUseDuration : state.offHandUseDuration;
    float timeHeld = useDuration - (state.useItemRemainingTicks - partialTicks + 1.0F);
    float progress = Math.clamp(timeHeld / 10F, 0.0F, 1.0F);
    float forward = bronze$easeOutQuart(Math.clamp(progress / 0.3F, 0.0F, 1.0F));
    float resetProgress = Math.clamp((progress - 0.3F) / 0.7F, 0.0F, 1.0F);
    float reset = bronze$easeOut(resetProgress);
    float resetArc = Mth.sin(resetProgress * (float) Math.PI);
    float tipRaise = Math.clamp((progress - 0.25F) / 0.05F, 0.0F, 1.0F) * (1.0F - resetProgress);

    poseStack.translate(0.0F, 0.15F * resetArc, -0.82F * forward * (1.0F - reset));
    poseStack.rotateDegrees(Axis.XP, 16.0F * tipRaise);
  }

  @Unique
  private static float bronze$easeOut(float value) {
    return 1.0F - (1.0F - value) * (1.0F - value);
  }

  @Unique
  private static float bronze$easeOutQuart(float value) {
    float i = 1.0F - value;
    return 1.0F - i * i * i * i;
  }
}
