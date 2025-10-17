package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Tasks extends ArrayList<Task> {


    void format( Writer writer) throws IOException {
        for (Task task : this) {
            writer.write(String.format("[%c] %d: %s%n", (task.isDone() ? 'x' : ' '), task.getId(), task.getDescription()));
        }
    }

    void formatProject(Writer writer, Map<String, List<Task>> tasks) throws IOException {
        for (Map.Entry<String, List<Task>> project : tasks.entrySet()) {
            writer.write(project.getKey());
            writer.write("\n");
            Tasks projectTasks = new Tasks();
            projectTasks.addAll(project.getValue());
            projectTasks.format(writer);
        }
    }
}
