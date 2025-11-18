package com.codurance.training.tasks;

import com.codurance.training.tasks.TaskCommands.Command;

import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public final class TaskList {

    private final Projects projects = new Projects();
    private final Writer writer;
    private long lastId = 0;
    private final Map<String, Command> commands = new HashMap<>();

    public TaskList(Writer writer) {
        this.writer = writer;
        registerCommands();
    }

    private void registerCommands() {
        commands.put("show", new TaskCommands.ShowCommand(projects, writer));
        commands.put("add", new TaskCommands.AddCommand(projects, this::nextId));
        commands.put("check", new TaskCommands.CheckCommand(projects));
        commands.put("uncheck", new TaskCommands.UncheckCommand(projects));
    }

    public void execute(String commandLine) throws Exception {
        String[] commandRest = commandLine.split(" ", 2);
        String command = commandRest[0];
        String arguments = commandRest.length > 1 ? commandRest[1] : "";

        Command cmd = commands.get(command);
        if (cmd == null) {
            throw new IllegalArgumentException("Unknown command: " + command);
        }
        cmd.execute(arguments);
    }

    private long nextId() {
        return ++lastId;
    }
}
