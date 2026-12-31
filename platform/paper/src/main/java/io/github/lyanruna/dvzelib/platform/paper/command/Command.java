package io.github.lyanruna.dvzelib.platform.paper.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

public interface Command {

    String name();
    String description();
    void build(LiteralArgumentBuilder<CommandSourceStack> root);

}
