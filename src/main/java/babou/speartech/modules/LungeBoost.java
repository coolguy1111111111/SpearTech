package babou.speartech.modules;

import meteordevelopment.meteorclient.events.entity.player.DoAttackEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;

/**
 * Adds a configurable movement impulse on a spear
 * attack with a charged spear.
 */
public final class LungeBoost extends SpearModule {
    private final SettingGroup general = settings.getDefaultGroup();

    private final Setting<Double> horizontalBoost = general.add(new DoubleSetting.Builder()
        .name("horizontal-boost")
        .description("Extra forward impulse added after a spear piercing attack.")
        .defaultValue(0.75)
        .min(0.0)
        .max(8.0)
        .sliderRange(0.0, 3.0)
        .build()
    );

    private final Setting<Double> verticalBoost = general.add(new DoubleSetting.Builder()
        .name("vertical-boost")
        .description("Extra vertical impulse. Zero keeps the boost horizontal.")
        .defaultValue(0.0)
        .min(-2.0)
        .max(4.0)
        .sliderRange(-1.0, 2.0)
        .build()
    );

    private final Setting<Boolean> requireLunge = general.add(new BoolSetting.Builder()
        .name("require-lunge")
        .description("Requires the selected spear to have the Lunge enchantment.")
        .defaultValue(true)
        .build()
    );

    private final Setting<Boolean> scaleByLevel = general.add(new BoolSetting.Builder()
        .name("scale-by-level")
        .description("Scales the added impulse with the Lunge enchantment level.")
        .defaultValue(true)
        .visible(requireLunge::get)
        .build()
    );

    public LungeBoost() {
        super("lunge-boost", "Adds configurable extra impulse after a Lunge spear attack.");
    }

    // Runs on the client, so it also works on remote servers. Lowest priority lets
    // Spear Swap and Spear Cooldown act on the attack first.
    @EventHandler(priority = EventPriority.LOWEST)
    private void onAttack(DoAttackEvent event) {
        if (!canRun() || event.isCancelled()) return;

        ItemStack stack = mc.player.getMainHandItem();
        if (!stack.is(ItemTags.SPEARS)) return;
        if (mc.player.getAttackStrengthScale(0.0f) < 0.99f) return;

        int lungeLevel = Utils.getEnchantmentLevel(stack, Enchantments.LUNGE);
        if (requireLunge.get() && lungeLevel <= 0) return;

        double levelScale = scaleByLevel.get() && lungeLevel > 0 ? lungeLevel : 1.0;
        Vec3 impulse = horizontalDirection(mc.player.getLookAngle())
            .scale(horizontalBoost.get() * levelScale)
            .add(0.0, verticalBoost.get() * levelScale, 0.0);

        mc.player.push(impulse.x, impulse.y, impulse.z);
    }

    private static Vec3 horizontalDirection(Vec3 lookDirection) {
        Vec3 horizontal = new Vec3(lookDirection.x, 0.0, lookDirection.z);

        if (horizontal.lengthSqr() <= 1.0E-7) {
            return Vec3.ZERO;
        }

        return horizontal.normalize();
    }

    @Override
    public String getInfoString() {
        return "+" + horizontalBoost.get();
    }
}
