package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Projects extends LinkedHashMap<String, List<Task>> {



     void format(Writer writer) throws IOException {
        for (Map.Entry<String, List<Task>> project : this.entrySet()) {
            writer.write(project.getKey() + "\n");

            Tasks tasks = new Tasks();
            tasks.addAll(project.getValue());
            tasks.format(writer);
        }
    }

    public void addProjectName(String name){
         this.put(name , new Tasks());
    }

    public List<Task>findProject(String name){
         return this.get(name);
    }

   public void addTaskToProject(String projectName , Task task){
          List<Task> projectTasks = findProject(projectName);
          if(projectTasks == null){
              throw new IllegalArgumentException("Unknow Project " + projectName);
          }
          projectTasks.add(task);
   }

}
