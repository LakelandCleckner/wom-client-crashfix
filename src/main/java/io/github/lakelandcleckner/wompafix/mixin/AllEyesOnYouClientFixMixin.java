package io.github.lakelandcleckner.wompafix.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.api.event.types.entity.DodgeEvent;
import yesman.epicfight.skill.SkillContainer;

/** The skill's listener casts the level to a ServerLevel, so it may only run on the server side. */
@Mixin(targets = "reascer.wom.skill.identity.AllEyesOnYouSkill", remap = false)
public abstract class AllEyesOnYouClientFixMixin {
    @Inject(method = "lambda$onInitiate$0(Lyesman/epicfight/skill/SkillContainer;Lyesman/epicfight/api/event/types/entity/DodgeEvent;)V",
            at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private static void wompafix$skipOnClient(SkillContainer container, DodgeEvent event, CallbackInfo ci) {
        if (container != null && container.getExecutor() != null && container.getExecutor().isLogicalClient()) ci.cancel();
    }
}
