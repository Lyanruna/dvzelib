package io.github.lyanruna.dvzelib.platform.paper.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.github.lyanruna.dvzelib.api.registry.Registry;
import io.github.lyanruna.dvzelib.common.key.Key;
import io.github.lyanruna.dvzelib.core.registry.DefaultRegistry;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.Plugin;

import java.util.Objects;

public class CommandRegistrar {

    private final Plugin plugin;
    private final Registry<Command> commandRegistry = new DefaultRegistry<>();

    public CommandRegistrar(Plugin plugin) {
        Objects.requireNonNull(plugin);
        this.plugin = plugin;
    }

    public void register(String namespace, Command command) {
        Objects.requireNonNull(namespace);
        Objects.requireNonNull(command);

        commandRegistry.register(Key.of(namespace, "command/" + command.name()), command);
        plugin.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal(command.name());
            command.build(root);
            buildHelp(command, root);

            event.registrar().register(root.build(), command.description());
        });
    }

    private void buildHelp(Command command, LiteralArgumentBuilder<CommandSourceStack> root) {
        Objects.requireNonNull(root);
        root.then(Commands.literal("help")
                .executes(context -> {
                    context.getSource().getSender().sendMessage(command.description());
                    return com.mojang.brigadier.Command.SINGLE_SUCCESS;
                }));
    }

}
