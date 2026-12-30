package io.github.i218.scalablesablecompat;

import java.lang.reflect.Method;

import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(ScalableSableCompat.MOD_ID)
public final class ScalableSableCompat {
    public static final String MOD_ID = "scalable_sable_compat";
    public static final String NAME = "Scalable Sable Compatibility";
    static final String TARGET = "dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot";
    private static final Logger LOG = LoggerFactory.getLogger(NAME);

    public ScalableSableCompat() {
        NeoForge.EVENT_BUS.addListener(ScalableSableCompat::onServerAboutToStart);
    }

    /**
     * Reports in the log whether the light fix is in Sable's plot class.
     * <p>
     * The injector is optional ({@code defaultRequire: 0}), so a future Sable whose constructor no
     * longer matches loads without the fix instead of crashing; this tells the user. The handler is
     * merged into the class even when the injection misses, so the check looks for the bridge method
     * that MixinExtras generates only for a wrapped {@code new LevelLightEngine(...)}.
     */
    private static void onServerAboutToStart(ServerAboutToStartEvent event) {
        String lux = ModList.get().isLoaded("scalablelux") ? "present" : "not installed";
        Method[] methods;
        try {
            methods = Class.forName(TARGET, false, ScalableSableCompat.class.getClassLoader()).getDeclaredMethods();
        } catch (ClassNotFoundException | LinkageError e) {
            LOG.error("Light fix NOT applied: could not load {}: {}", TARGET, e.toString());
            return;
        }
        boolean bridge = false;
        for (Method method : methods) {
            String name = method.getName();
            bridge |= name.startsWith("mixinextras$bridge$") && name.contains("LevelLightEngine");
        }
        if (bridge) {
            LOG.info("Light fix applied to {} (ScalableLux {})", TARGET, lux);
        } else {
            LOG.error("Light fix NOT applied: the constructor of {} does not match this version of the mod"
                    + " (ScalableLux {}). Sub-levels may stay dark with ScalableLux; please report it.", TARGET, lux);
        }
    }
}
