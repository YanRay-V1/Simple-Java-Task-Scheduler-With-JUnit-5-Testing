//package taskscheduler;
//
//import java.util.InputMismatchException;
//import java.util.PriorityQueue;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.Scanner;
//
//
//public class TaskScheduler {
//    static PriorityQueue<Task> pendingTaskPriorityQueue = new PriorityQueue<>();
//    static HashMap<Integer,Task> tasksHashMap = new HashMap<>();
//    static ArrayList<Task> completedTasksList = new ArrayList<>();
//    static ArrayList<Task> cancelledTasksList = new ArrayList<>();
//    Scanner scanTask;
//
//    public static void init(Scanner scanner) {
//        scanTask = scanner;
//    }
//
////    public static void addTask() {//1 - add a task
////        try {
////            System.out.print("Enter task name: ");
////            String taskName = scanTask.nextLine();
////
////            System.out.print("Enter priority: ");
////            Priority taskPriority = Priority.valueOf(scanTask.nextLine().toUpperCase());
////
////            System.out.print("Enter estimated duration: ");
////            int taskEDuration = scanTask.nextInt();
////            scanTask.nextLine();
////            if (taskEDuration <= 0) {
////                System.out.println("Enter a valid duration");
////                return;
////            }
////
////
////
////            Task newTask = new Task(taskName, taskPriority, taskEDuration);
////            tasksHashMap.put(newTask.getId(), newTask);
////            pendingTaskPriorityQueue.add(newTask);
////
////            System.out.println("\nTask created successfully.");
////            System.out.println("Task ID: " + newTask.getId() + "\n");
////
////        } catch (IllegalArgumentException e) {
////            System.out.println("Enter a Valid data type.");
////        } catch (Exception e) {
////            e.printStackTrace();
////        }
////    }
//
//    public static void viewPendingTasks() {//2 - view pending tasks
//        var copyPriorityQueue = new PriorityQueue<Task>(pendingTaskPriorityQueue);
////        if(copyPriorityQueue.isEmpty()) {
////            System.out.println("No tasks are currently pending.");
////        } else {
////            while(!copyPriorityQueue.isEmpty()) {
////                System.out.println(copyPriorityQueue.poll());
////            }
////            System.out.println();
////        }
//    }
//
//    public static void completeNextTask() {//3 - Complete the next task
//        try {
////            Task removedTask = pendingTaskPriorityQueue.poll();
////
////            if (removedTask != null) {
////                removedTask.setStatus(Status.COMPLETED);
////                System.out.println("Task ID "+ removedTask.getId() + " has been completed.\n");
////            } else {
////                throw new NullPointerException("null pointer is here :D");
////            }
////
////            completedTasksList.add(removedTask);
//        } catch (NullPointerException e) {
//            System.out.println("There are currently no pending tasks");
//        }
//
//    }
//    public static void cancelTask() {//4 - Cancel a task
//        try {
////
////            System.out.print("Enter task ID: ");
////            int taskID = scanTask.nextInt();
////            scanTask.nextLine();
////            Task cancelledTask = tasksHashMap.get(taskID);
////            if (cancelledTask == null) {
////                throw new NullPointerException();
////            }
////
////            cancelledTask.setStatus(Status.CANCELLED);
////
////            pendingTaskPriorityQueue.remove(cancelledTask);
////            cancelledTasksList.add(cancelledTask);
//            System.out.println("Task ID "+ cancelledTask.getId() + " has been cancelled.\n");
//        } catch (NullPointerException e) {
//            System.out.println("This Task's ID does not exist.");
//        } catch (InputMismatchException e) {
//            System.out.println("Please enter a valid numeric task ID.");
//        }
//    }
//    public static void searchTask() {//5 - Search for a task
//        try {
//
//            System.out.print("Enter task ID: ");
//            int taskID = scanTask.nextInt();
//            scanTask.nextLine();
//            Task taskRequested = tasksHashMap.get(taskID);
//            if (taskRequested == null) {
//                throw new NullPointerException();
//            }
//            System.out.print("Task ID: " + taskRequested.getId() + ", Details: ");
//            System.out.print(taskRequested);
//
//        } catch (NullPointerException e) {
//            System.out.println("Task not Found");
//        } catch (InputMismatchException e) {
//            System.out.println("Please enter a valid numeric task ID.");
//        }
//    }
//    public static void viewCompletedTasks() {//6 - View completed tasks
//        if (completedTasksList.isEmpty()) {
//            System.out.println("No task has been completed yet.");
//        } else {
//            for (var task: completedTasksList) {
//                System.out.println(task);
//            }
//        }
//    }
//    public static void showStatistics() {//7 - View tasks statistics
////        int pendingTaskPQSize = pendingTaskPriorityQueue.size();
////        int completedTasksLSize = completedTasksList.size();
////        int cancelledTasksLSize = cancelledTasksList.size();
////        System.out.println("Task Statistics:- ");
////        System.out.println("\tNumber of total tasks: " + (pendingTaskPQSize + completedTasksLSize + cancelledTasksLSize)+ ". ");
////        System.out.println("\tNumber of pending tasks: " + pendingTaskPQSize + ". ");
////        System.out.println("\tNumber of completed tasks: " + completedTasksLSize + ". ");
////        System.out.println("\tNumber of cancelled tasks: " + cancelledTasksLSize + ". ");
////        int totalPDuration = 0;
////        for (var task : pendingTaskPriorityQueue) {
////            totalPDuration += task.getEstimatedDuration();
////        }
////        System.out.println("\tTotal Estimated Duration of all tasks: " + totalPDuration + ". ");
//    }
//
//}
