package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TasksTest extends TestCase {

    @Test
    public void testFormatSingleTaskDone() throws IOException {
        // Arrange
        Task task = new Task(1, "Write code", true); // done task
        List<Task> taskList = new ArrayList<>();
        taskList.add(task);
        Map.Entry<String, List<Task>> project = new AbstractMap.SimpleEntry<>("Project1", taskList);

        Writer writer = new StringWriter();

        // Act
        Tasks.format(project, writer);

        // Assert
        String expected = "[x] 1: Write code\n";
        assertEquals(expected, writer.toString());
    }



}