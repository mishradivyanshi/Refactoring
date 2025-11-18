package com.codurance.training.tasks;

import java.io.Writer;
import java.util.List;
import java.util.Map;

import static java.lang.System.out;

public class TaskCommands {


    public interface Command {
        void execute(String arguments) throws Exception;
    }

 //show command
    public static class ShowCommand implements Command {
        private final Projects projects;
        private final Writer writer;

        public ShowCommand(Projects projects, Writer writer) {
            this.projects = projects;
            this.writer = writer;
        }

        @Override
        public void execute(String arguments) throws Exception {
            projects.format(writer);
        }
    }

    // add Command
    public static class AddCommand implements Command {
        private final Projects projects;
        private final IdGenerator idGenerator;

        public interface IdGenerator {
            long nextId();
        }

        public AddCommand(Projects projects, IdGenerator idGenerator) {
            this.projects = projects;
            this.idGenerator = idGenerator;
        }

        @Override
        public void execute(String arguments) {
            String[] subParts = arguments.split(" ", 2);
            String type = subParts[0];

            if (type.equals("project")) {
                projects.addProjectName(subParts[1]);
            } else if (type.equals("task")) {
                String[] projectTask = subParts[1].split(" ", 2);
                String project = projectTask[0];
                String description = projectTask[1];
                Task newTask = new Task(idGenerator.nextId(), description, false);
                projects.addTaskToProject(project, newTask);
            }
        }
    }

    // ---- CHECK ----
    public static class CheckCommand implements Command {
        protected final Projects projects;

        public CheckCommand(Projects projects) {
            this.projects = projects;
        }

        @Override
        public void execute(String idString) {
            setDone(idString, true);
        }

        protected void setDone(String idString, boolean done) {
            int id = Integer.parseInt(idString);
            if (updateTaskStatus(done, id)) return;
            out.printf("Could not find a task with an ID of %d.%n", id);
        }

        private boolean updateTaskStatus(boolean done, int id) {
            for (Map.Entry<String, List<Task>> project : projects.entrySet()) {
                for (Task task : project.getValue()) {
                    if (task.getId() == id) {
                        task.setDone(done);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    // ---- UNCHECK ----
    public static class UncheckCommand extends CheckCommand {
        public UncheckCommand(Projects projects) {
            super(projects);
        }

        @Override
        public void execute(String idString) {
            setDone(idString, false);
        }
    }
}
