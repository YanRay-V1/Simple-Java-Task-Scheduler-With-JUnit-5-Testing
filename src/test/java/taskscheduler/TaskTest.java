package taskscheduler;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    private static Task sampleTask;
    private static Task secondSampleTask;

    @BeforeAll
    static void setUp(){
        sampleTask = new Task("sample task", Priority.HIGH, 10);
        secondSampleTask = new Task("second sample task", Priority.HIGH, 11);
    }

    @AfterAll
    static void breakDown(){
        sampleTask = null;
        secondSampleTask = null;
    }

    @Test
    void TaskIdIterationTest(){
        assertEquals(sampleTask.getId() + 1, secondSampleTask.getId());
    }

    @Test
    void TaskStatusPendingTest(){
        assertEquals(Status.PENDING,sampleTask.getStatus());
    }

    @Test
    void TaskComparisonTest(){
        assertEquals(0,sampleTask.compareTo(secondSampleTask));
    }

    @Test
    void TaskStringTest(){
        assertEquals("Task ID: 101, Task Name: sample task, Status: PENDING, Priority: HIGH. ",sampleTask.toString());
    }
}