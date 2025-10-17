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
        Tasks tasks = new Tasks();
        tasks.add(new Task(1, "Write code", true));

        StringWriter writer = new StringWriter();
        tasks.format(writer);

        String expected = "[x] 1: Write code\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testFormatSingleTaskNotDone() throws IOException {
        Tasks tasks = new Tasks();
        tasks.add(new Task(2, "Review code", false));

        StringWriter writer = new StringWriter();
        tasks.format(writer);

        String expected = "[ ] 2: Review code\n";
        assertEquals(expected, writer.toString());
    }




    }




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




