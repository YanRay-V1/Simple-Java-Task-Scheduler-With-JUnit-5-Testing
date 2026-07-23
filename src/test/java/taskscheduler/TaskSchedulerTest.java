package taskscheduler;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.util.Scanner;

class TaskSchedulerTest {

    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUpStreams() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    @Test
    void addTaskTest() {
        String testInput = "Fix login issue\nHIGH\n10\n";
        System.setIn(new ByteArrayInputStream(testInput.getBytes()));

        // Initialize TaskScheduler with a Scanner from the new System.in
        Main.main();
        TaskScheduler.init(new Scanner(System.in));

        TaskScheduler.addTask();

        String output = outContent.toString();
        assertTrue(output.contains("Task created successfully"));
        assertEquals(1, TaskScheduler.tasksHashMap.size());
    }
}