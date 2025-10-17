package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.*;

public class TasksTest extends TestCase {

    @Test
    public void testFormatSingleTaskDone() throws IOException {
        // Arrange
//        @Test
//        public void testFormatSingleTaskDone() throws IOException {
//            // Arrange
//            Task task = new Task(1, "Write code", true); // done task
//            List<Task> taskList = new ArrayList<>();
//            taskList.add(task);
//
//            // Assuming your format method is non-static and belongs to a Tasks class that holds List<Task>
//            Tasks tasks = new Tasks(taskList); // pass the list to Tasks object
//            Writer writer = new StringWriter();
//
//            // Act
//            tasks.format(writer); // call instance method
//
//            // Assert
//            String expected = "[x] 1: Write code\n";
//            assertEquals(expected, writer.toString());
//        }



//    @Test
//    public void testSingleProjectSingleTask() throws IOException {
//        Map<String, List<Task>> tasks = new LinkedHashMap<>();
//        tasks.put("ProjectX", Collections.singletonList(new Task("TaskX")));
//
//        StringWriter writer = new StringWriter();
//        Tasks.formatProject(writer, tasks);
//
//        String expectedOutput = "ProjectX\n- TaskX\n";
//        assertEquals(expectedOutput, writer.toString());
//    }




}