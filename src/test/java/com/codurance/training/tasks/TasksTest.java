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


//    public void testFormatProjectSingleProject() throws IOException {
//        Map<String, List<Task>> projectMap = new LinkedHashMap<>();
//        List<Task> projectTasks = Arrays.asList(
//                new Task(1, "Write code", true),
//                new Task(2, "Review code", false)
//        );
//        projectMap.put("ProjectA", projectTasks);
//
//        Tasks tasks = new Tasks();
//        StringWriter writer = new StringWriter();
//        tasks.formatProject(writer, projectMap);
//
//        String expected = "ProjectA\n" +
//                "[x] 1: Write code\n" +
//                "[ ] 2: Review code\n";
//        assertEquals(expected, writer.toString());
//    }
//
//
//    public void testFormatProjectMultipleProjects() throws IOException {
//        Map<String, List<Task>> projectMap = new LinkedHashMap<>();
//        projectMap.put("ProjectA", Arrays.asList(new Task(1, "Write code", true)));
//        projectMap.put("ProjectB", Arrays.asList(new Task(2, "Review code", false)));
//
//        Tasks tasks = new Tasks();
//        StringWriter writer = new StringWriter();
//        tasks.formatProject(writer, projectMap);
//
//        String expected = "ProjectA\n" +
//                "[x] 1: Write code\n" +
//                "ProjectB\n" +
//                "[ ] 2: Review code\n";
//        assertEquals(expected, writer.toString());
//    }



    public void testFormatProjectSingleProjectSingleTask() throws IOException {

        Tasks taskList = new Tasks();
        taskList.add(new Task(1, "Write code", true));

        Map<String, Tasks> projectMap = new LinkedHashMap<>();
        projectMap.put("ProjectA", taskList);

        StringWriter writer = new StringWriter();
        Tasks tasks = new Tasks();

        tasks.formatProject(writer, projectMap);

        String expected = "ProjectA\n[x] 1: Write code\n";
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




