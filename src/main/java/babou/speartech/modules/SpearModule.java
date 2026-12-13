package babou.speartech.modules;

import babou.speartech.SpearTechAddon;
import meteordevelopment.meteorclient.systems.modules.Module;

/**
 * Shared base class for Spear Tech modules.
 */
public abstract class SpearModule extends Module {
    protected SpearModule(String name, String description) {
        super(SpearTechAddon.CATEGORY, name, description);
    }

    protected final boolean canRun() {
        return isActive()
            && mc.player != null
            && mc.level != null;
    }
}
