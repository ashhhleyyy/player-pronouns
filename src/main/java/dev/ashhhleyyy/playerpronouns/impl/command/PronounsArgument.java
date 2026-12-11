package dev.ashhhleyyy.playerpronouns.impl.command;

import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.ashhhleyyy.playerpronouns.impl.data.PronounList;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion;

import java.util.Locale;

public class PronounsArgument {

    private static final ServerOnlyCustomSuggestion SUGGESTIONS = (server, context, builder) -> {
        String remaining = builder.getRemainingLowerCase();

        for (String pronouns : PronounList.get().getCalculatedPronounStrings().keySet()) {
            if (pronouns.toLowerCase(Locale.ROOT).startsWith(remaining)) {
                builder.suggest(pronouns);
            }
        }

        return builder.buildFuture();
    };

    private PronounsArgument() {
    }

    public static RequiredArgumentBuilder<CommandSourceStack, String> pronouns(String name) {
        return Commands.argument(name, StringArgument.greedyString())
                .suggests(SUGGESTIONS.toBrigadier());
    }
}
