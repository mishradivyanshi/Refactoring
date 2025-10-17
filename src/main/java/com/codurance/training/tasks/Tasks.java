package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.Map;

public class Tasks {


    static void format(Map.Entry<String, List<Task>> project, Writer writer) throws IOException {
        for (Task task : project.getValue()) {
            writer.write(String.format("[%c] %d: %s%n", (task.isDone() ? 'x' : ' '), task.getId(), task.getDescription()));
        }
    }

    static void formatProject(Writer writer, Map<String, List<Task>> tasks) throws IOException {
        for (Map.Entry<String, List<Task>> project : tasks.entrySet()) {
            writer.write(project.getKey());
            writer.write("\n");
            format(project, writer);
        }
    }
}
