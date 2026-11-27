package net.cnkd.example;

import net.rwhps.server.plugin.api.CnkdPlugin;
import net.rwhps.server.plugin.api.PluginContext;

public final class MinimalPlugin implements CnkdPlugin {
    @Override
    public void onEnable(PluginContext context) {
        context.commands().registerPlayer(
            "hello",
            "",
            "Reply with a greeting",
            invocation -> invocation.reply("Hello from CNKD NEXT")
        );
    }
}
