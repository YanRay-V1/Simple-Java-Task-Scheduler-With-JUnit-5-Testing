package taskscheduler;

import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.List;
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

    @Test
    void completeNextTaskNotFoundTest(){
        assertThrows(NullPointerException.class, ()->{
            taskManager.completeNextTask();
        });
    }

    @Test
    void completeNextTaskInCompletedListTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.completeNextTask();
        List<Task> actualResultList = taskManager.getCompletedTasksList();
        assertEquals(expectedResult, actualResultList.getFirst());
    }

    @Test
    void completeNextTaskCompletedStatusTest(){
        Task actualResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.completeNextTask();
        assertEquals(Status.COMPLETED,actualResult.getStatus());
    }

    @Test
    void cancelTaskTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        Task actualResult = taskManager.cancelTask(expectedResult.getId());
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void cancelTaskNotFoundTest(){
        assertThrows(NullPointerException.class,() ->{
           taskManager.cancelTask(0);
        });
    }

    @Test
    void cancelTaskInCancelledListTest(){
        Task testTask = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        Task expectedResult = taskManager.cancelTask(testTask.getId());
        List<Task> actualResultList = taskManager.getCancelledTasksList();
        assertEquals(expectedResult, actualResultList.getFirst());
    }

    @Test
    void cancelTaskCancelledStatusTest(){
        Task testTask = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.cancelTask(testTask.getId());
        assertEquals(Status.CANCELLED,testTask.getStatus());
    }

    @Test
    void searchTaskFindingPENDNGStatusTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        Task actualResult = taskManager.searchTask(expectedResult.getId());
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void searchTaskFindingCANCELLEDStatusTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.cancelTask(expectedResult.getId());
        Task actualResult = taskManager.searchTask(expectedResult.getId());
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void searchTaskFindingCOMPLETEDStatusTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.completeNextTask();
        Task actualResult = taskManager.searchTask(expectedResult.getId());
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void searchTaskNotFoundTest(){
        assertThrows(NullPointerException.class,() ->{
            taskManager.searchTask(0);
        });
    }

}