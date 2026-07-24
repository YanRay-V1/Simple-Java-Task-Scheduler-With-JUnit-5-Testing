package taskscheduler;

import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.HashMap;

public class TaskManager {
    private final PriorityQueue<Task> pendingTaskPriorityQueue = new PriorityQueue<>();
    private final HashMap<Integer,Task> tasksHashMap = new HashMap<>();
    private final ArrayList<Task> completedTasksList = new ArrayList<>();
    private final ArrayList<Task> cancelledTasksList = new ArrayList<>();


    public ArrayList<Task> getCompletedTasksList() {return completedTasksList;}
    public ArrayList<Task> getCancelledTasksList() {return cancelledTasksList;}

    public Task addTask(String taskName, Priority priority, int estimatedDuration) {
        if(estimatedDuration <= 0) {
            System.out.println("Enter a valid Duration");
            return null;
        }
        Task newTask = new Task(taskName, priority, estimatedDuration);
        tasksHashMap.put(newTask.getId(), newTask);
        pendingTaskPriorityQueue.add(newTask);

        return newTask;
    }

    public PriorityQueue<Task> viewPendingTasks() {
        var copyPriorityQueue = new PriorityQueue<>(pendingTaskPriorityQueue);
        if(copyPriorityQueue.isEmpty()) {
            System.out.println("No tasks are currently pending.");
            return null;
        } else {
            return copyPriorityQueue;
        }
    }

    public Task completeNextTask() {
        Task completedTask = pendingTaskPriorityQueue.poll();
        if (completedTask == null) {
            throw new NullPointerException("No tasks have been added yet.");
        } else {
            completedTask.setStatus((Status.COMPLETED));
            completedTasksList.add(completedTask);
            return completedTask;
        }

    }

    public Task cancelTask(int cancelledTaskId) {
        Task cancelledTask = tasksHashMap.get(cancelledTaskId);
        if (cancelledTask == null) {
            throw new NullPointerException("Task to be cancelled does not exist.");
        } else {
            cancelledTask.setStatus(Status.CANCELLED);
            pendingTaskPriorityQueue.remove(cancelledTask);
            cancelledTasksList.add(cancelledTask);
            return cancelledTask;
        }
    }

    public Task searchTask(int taskId){
        Task requestedTask = tasksHashMap.get(taskId);
        if (requestedTask == null) {
            throw new NullPointerException("Task does not exist.");
        } else {
            return requestedTask;
        }
    }

    public void viewCompletedTasks(){
        if(completedTasksList.isEmpty()) {//was canceled tasks list instead
            System.out.println("No task(s) have been completed yet.");
        } else {
            System.out.println("List of completed Task(s): ");
            completedTasksList.forEach(System.out::println);
            System.out.println();
        }
    }

    public void showStatistics() throws InterruptedException {
        int pendingTaskPQSize = pendingTaskPriorityQueue.size();
        int completedTasksLSize = completedTasksList.size();
        int cancelledTasksLSize = cancelledTasksList.size();
        if(pendingTaskPQSize == 0 && completedTasksLSize == 0 && cancelledTasksLSize == 0) {
            System.out.println("No tasks have been added to the scheduler yet.");
        } else {
            System.out.println("Task Statistics:- ");
            System.out.println("\tNumber of pending tasks: " + pendingTaskPQSize + ". ");
            System.out.println("\tNumber of completed tasks: " + completedTasksLSize + ". ");
            System.out.println("\tNumber of cancelled tasks: " + cancelledTasksLSize + ". ");
            System.out.println("\tNumber of total tasks: " + (pendingTaskPQSize + completedTasksLSize + cancelledTasksLSize)+ ". ");
            int totalPDuration = pendingTaskPriorityQueue.stream()
                    .mapToInt(Task::getEstimatedDuration)
                    .sum();

            System.out.println("\tTotal Estimated Duration of all tasks: " + totalPDuration + ". ");
        }


//        int totalPDuration = 0;
//        for (var task : pendingTaskPriorityQueue) {
//            totalPDuration += task.getEstimatedDuration();
//        }

    }
}
