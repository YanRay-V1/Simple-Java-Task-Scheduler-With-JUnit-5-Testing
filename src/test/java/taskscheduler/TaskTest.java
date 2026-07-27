package taskscheduler;

import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import net.serenitybdd.annotations.Steps;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SerenityJUnit5Extension.class)
class TaskTest {
    @Steps()
    private static Task sampleTask;
    private static Task secondSampleTask;

    @BeforeAll
    static void setUp(){

        sampleTask = new Task("sample task", Priority.HIGH, 10);
        secondSampleTask = new Task("second sample task", Priority.HIGH, 11);
        System.out.println("Creation of two sample tasks.");
    }

    @AfterAll
    static void breakDown(){
        sampleTask = null;
        secondSampleTask = null;
        System.out.println("Cleaning of two sample tasks.");
    }

    @Test
    @DisplayName("test task id iteration.")
    void TaskIdIterationTest(){
        assertEquals(sampleTask.getId() + 1, secondSampleTask.getId());
    }

    @Test
    @DisplayName("test task status setting to pending by default.")
    void TaskStatusPendingTest(){
        assertEquals(Status.PENDING,sampleTask.getStatus());
    }

    @Test
    @DisplayName("test task comparison based on priority and creation time.")
    void TaskComparisonTest(){
        assertEquals(0,sampleTask.compareTo(secondSampleTask));
    }

    @Test
    @DisplayName("test task string output.")
    void TaskStringTest(){
        assertEquals("Task ID: " + sampleTask.getId() + ", Task Name: sample task, Status: PENDING, Priority: HIGH. ",sampleTask.toString());
    }
}