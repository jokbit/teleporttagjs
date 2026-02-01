package org.jokbit.teleporttagjs.kjs;

import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.BindingsEvent;

public class TeleportTagKjsPlugin extends KubeJSPlugin {
    @Override
    public void registerBindings(BindingsEvent event) {
        event.add("TeleportTager", new TeleportTagBindings());
    }
}
