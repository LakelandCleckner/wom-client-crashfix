package io.github.lakelandcleckner.wompafix.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.api.event.types.animation.StartActionEvent;
import yesman.epicfight.skill.SkillContainer;

/** The skill's listener casts the level to a ServerLevel, so it may only run on the server side. */
@Mixin(targets = "reascer.wom.skill.passive.LatentRetributionSkill", remap = false)
public abstract class LatentRetributionClientFixMixin {
    @Inject(method = "lambda$onInitiate$2(Lyesman/epicfight/skill/SkillContainer;Lyesman/epicfight/api/event/types/animation/StartActionEvent;)V",
            at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private void wompafix$skipOnClient(SkillContainer container, StartActionEvent event, CallbackInfo ci) {
        if (container != null && container.getExecutor() != null && container.getExecutor().isLogicalClient()) ci.cancel();
    }
}
