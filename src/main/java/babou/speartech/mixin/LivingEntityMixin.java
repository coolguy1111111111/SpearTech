package babou.speartech.mixin;

import babou.speartech.modules.OneShot;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Attack-damage hook used by One Shot.
 */
@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "getAttributeValue", at = @At("RETURN"), cancellable = true)
    private void spearTech$modifyAttackDamage(
        Holder<Attribute> attribute,
        CallbackInfoReturnable<Double> cir
    ) {
        if (!attribute.equals(Attributes.ATTACK_DAMAGE)) return;
        if (!((Object) this instanceof Player player)) return;

        OneShot oneShot = Modules.get().get(OneShot.class);
        if (oneShot == null) return;

        cir.setReturnValue(oneShot.modifyAttackDamage(player, cir.getReturnValueD()));
    }
}
