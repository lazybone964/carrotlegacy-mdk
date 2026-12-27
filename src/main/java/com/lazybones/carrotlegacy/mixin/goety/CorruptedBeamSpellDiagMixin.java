package com.lazybones.carrotlegacy.mixin.goety;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 临时诊断：确认腐化聚晶法术 CorruptedBeamSpell.SpellResult 是否被玩家法杖触发。
 * 仅在入口打一条日志，不改动任何逻辑。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.CorruptedBeamSpell")
public abstract class CorruptedBeamSpellDiagMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");

    @Inject(method = "SpellResult", at = @At("HEAD"))
    private void carrotlegacy$diagSpellResult(CallbackInfo ci) {
        LOGGER.info("[carrotlegacy] CorruptedBeamSpell.SpellResult HEAD entered");
    }
}
