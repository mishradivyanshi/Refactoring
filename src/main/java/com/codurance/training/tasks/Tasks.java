package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;

public class Tasks extends ArrayList<Task> {
     void format(Writer writer) throws IOException {
        for (Task task : this) {
            writer.write(String.format("[%c] %d: %s%n", (task.isDone() ? 'x' : ' '), task.getId(), task.getDescription()));
        }
    }

//    void format2(Writer writer, Map<String, List<Task>> projects) throws IOException {
//        for (Map.Entry<String, List<Task>> project : projects.entrySet()) {
//            writer.write(project.getKey());
//            writer.write("\n");
//
//            Tasks projectTasks = new Tasks();
//            projectTasks.addAll(project.getValue());
//            projectTasks.Format(writer);
//
////            for (Task task : project.getValue()) {
////                writer.write(String.format("[%c] %d: %s%n",
////                        (task.isDone() ? 'x' : ' '),
////                        task.getId(),
////                        task.getDescription()));
////            }
//        }
//    }

//public static void format2(Writer writer, Map<String, Tasks> projects) throws IOException {
//    for (Map.Entry<String, Tasks> project : projects.entrySet()) {
//        writer.write(project.getKey() + "\n");
//        project.getValue().Format(writer);
//    }
//}


}
