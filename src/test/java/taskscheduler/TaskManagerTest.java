package taskscheduler;

import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.*;

class TaskManagerTest {

    static private TaskManager taskManager;
    static private String testTaskName;
    static private Priority testPriority;
    static private int testEstimatedDuration;

    @BeforeEach
    void setUp(){
        taskManager = new TaskManager();
        testTaskName = "Fix Login Bug";
        testPriority = Priority.HIGH;
        testEstimatedDuration = 30;
    }

    @AfterEach
    void breakDown(){
        taskManager = null;
    }

    @Test
    void addTaskExistenceTest(){
        Task actualResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        assertEquals(actualResult, taskManager.searchTask(actualResult.getId()));
    }

    @Test
    void viewPendingTasksTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        PriorityQueue<Task> pendingTasksPQ = taskManager.viewPendingTasks();
        Task actualResult = pendingTasksPQ.stream()
                .findFirst()
                .orElse(null);
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void viewPendingTasksEmptyTasksTest(){
        assertNull(taskManager.viewPendingTasks());
    }

    @Test
    void completeNextTaskTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        Task actualResult = taskManager.completeNextTask();
        assertEquals(expectedResult,actualResult);
    }

}