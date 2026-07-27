package taskscheduler;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;


import java.util.List;
import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SerenityJUnit5Extension.class)
class TaskManagerTest {

    @Steps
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

    @Step("tests if the sample task is added that it exists in the task manager object.")
    @Test
    void addTaskExistenceTest(){
        Task actualResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        assertEquals(actualResult, taskManager.searchTask(actualResult.getId()));
    }

    @Step("tests that the sample task is in pending tasks priority queue and viewable by view pending tasks.")
    @Test
    void viewPendingTasksTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        PriorityQueue<Task> pendingTasksPQ = taskManager.viewPendingTasks();
        Task actualResult = pendingTasksPQ.stream()
                .findFirst()
                .orElse(null);
        assertEquals(expectedResult,actualResult);
    }

    @Step("tests that a taskManager object well return null if there are no tasks in the the object.")
    @Test
    void viewPendingTasksEmptyTasksTest(){
        assertNull(taskManager.viewPendingTasks());
    }

    @Step("tests that the sample task returned from the add task method is the same as the one completed.")
    @Test
    void completeNextTaskTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        Task actualResult = taskManager.completeNextTask();
        assertEquals(expectedResult,actualResult);
    }

    @Step("tests that an empty taskManager object well return a null pointer exception when trying to complete the next task.")
    @Test
    void completeNextTaskNotFoundTest(){
        assertThrows(NullPointerException.class, ()->{
            taskManager.completeNextTask();
        });
    }

    @Step("tests that the completed sample task is found in the completed list.")
    @Test
    void completeNextTaskInCompletedListTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.completeNextTask();
        List<Task> actualResultList = taskManager.getCompletedTasksList();
        assertEquals(expectedResult, actualResultList.getFirst());
    }

    @Step("tests that the completed sample task has the 'completed' status.")
    @Test
    void completeNextTaskCompletedStatusTest(){
        Task actualResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.completeNextTask();
        assertEquals(Status.COMPLETED,actualResult.getStatus());
    }

    @Step("tests that the sample task returned from the add task method is the same as the one cancelled.")
    @Test
    void cancelTaskTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        Task actualResult = taskManager.cancelTask(expectedResult.getId());
        assertEquals(expectedResult,actualResult);
    }

    @Step("tests that an empty taskManager object well return a null pointer exception when trying to cancel the task")
    @Test
    void cancelTaskNotFoundTest(){
        assertThrows(NullPointerException.class,() ->{
           taskManager.cancelTask(0);
        });
    }

    @Step("tests that the cancelled sample task is found in the cancelled list.")
    @Test
    void cancelTaskInCancelledListTest(){
        Task testTask = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        Task expectedResult = taskManager.cancelTask(testTask.getId());
        List<Task> actualResultList = taskManager.getCancelledTasksList();
        assertEquals(expectedResult, actualResultList.getFirst());
    }

    @Step("tests that the cancelled sample task has the 'camcelled' status.")
    @Test
    void cancelTaskCancelledStatusTest(){
        Task testTask = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.cancelTask(testTask.getId());
        assertEquals(Status.CANCELLED,testTask.getStatus());
    }

    @Step("tests that a task with the 'pending' status can be found using the search task method.")
    @Test
    void searchTaskFindingPENDNGStatusTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        Task actualResult = taskManager.searchTask(expectedResult.getId());
        assertEquals(expectedResult,actualResult);
    }

    @Step("tests that a task with the 'cancelled' status can be found using the search task method.")
    @Test
    void searchTaskFindingCANCELLEDStatusTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.cancelTask(expectedResult.getId());
        Task actualResult = taskManager.searchTask(expectedResult.getId());
        assertEquals(expectedResult,actualResult);
    }

    @Step("tests that a task with the 'completed' status can be found using the search task method.")
    @Test
    void searchTaskFindingCOMPLETEDStatusTest(){
        Task expectedResult = taskManager.addTask(testTaskName,testPriority,testEstimatedDuration);
        taskManager.completeNextTask();
        Task actualResult = taskManager.searchTask(expectedResult.getId());
        assertEquals(expectedResult,actualResult);
    }

    @Step("tests that using a non existent task id throws a null pointer exception.")
    @Test
    void searchTaskNotFoundTest(){
        assertThrows(NullPointerException.class,() ->{
            taskManager.searchTask(0);
        });
    }

}