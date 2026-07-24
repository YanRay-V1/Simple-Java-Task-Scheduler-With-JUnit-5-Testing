package taskscheduler;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;


public class Main {
     static void main() {
        int choice = 0;
        var scan = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        while (choice != 8) {
            try{
                System.out.println("\n------------------------------------\n");
                choice = 0;
                System.out.println("""
                        1. Add a task
                        2. View pending tasks
                        3. Complete the next task
                        4. Cancel a task
                        5. Search for a task
                        6. View completed tasks
                        7. View task statistics
                        8. Exit
                        """);
                System.out.print("Enter your choice: ");
                choice = scan.nextInt();
                scan.nextLine();
                System.out.println();
                if(choice < 1 || choice > 8) {
                    System.out.println("Enter a Valid choice!");
                    continue;
                }

                switch (choice) {
                    case 1://add
                        try {
                            System.out.print("Enter task name: ");
                            String taskName = scan.nextLine();

                            System.out.print("Enter priority(HIGH|MEDIUM|LOW): ");
                            Priority taskPriority = Priority.valueOf(scan.nextLine().toUpperCase());

                            System.out.print("Enter estimated duration: ");
                            int taskEDuration = scan.nextInt();
                            scan.nextLine();
                            Task newTask = taskManager.addTask(taskName, taskPriority, taskEDuration);
                            System.out.println("\nTask created successfully.\nTask ID: " + newTask.getId() + "\n");
                        }   catch (IllegalArgumentException e) {
                            System.out.println("Enter a Valid data type.");
                        }
                        break;
                    case 2://view pending
                        var pendingTasksPQ = taskManager.viewPendingTasks();
                        System.out.println();
                        System.out.println("Current Pending Tasks: ");
                        pendingTasksPQ.forEach(System.out::println);
                        System.out.println();
                        break;
                    case 3://complete
                        try{
                            Task completedTask = taskManager.completeNextTask();
                            System.out.println("Task ID: "+ completedTask.getId() + " has been completed.\n");
                        } catch (NullPointerException e){
                            throw new NullPointerException("null pointer is here :D");
                        }
                        break;
                    case 4://cancel
                        try {
                            System.out.print("Enter task ID to cancel: ");
                            int taskIdCancel = scan.nextInt();
                            scan.nextLine();
                            Task cancelledTask = taskManager.cancelTask(taskIdCancel);
                            System.out.println("Task ID: "+ cancelledTask.getId() + " has been cancelled.\n");
                        } catch(NullPointerException e) {
                            System.out.println("This Task's ID does not exist.");
                        } catch(InputMismatchException e) {
                            System.out.println("Please enter a valid numeric task ID.");
                        }
                        break;
                    case 5://search
                        try{
                            System.out.print("Enter task ID to search: ");
                            int taskIdSearch = scan.nextInt();
                            scan.nextLine();
                            Task foundTask = taskManager.searchTask(taskIdSearch);
                            System.out.print("Task ID: " + foundTask.getId() + ", Details: ");
                            System.out.print(foundTask);
                        }catch (NullPointerException e) {
                            System.out.println("Task not Found.");
                        } catch (InputMismatchException e) {
                            System.out.println("Please enter a valid numeric task ID.");
                        }
                        break;
                    case 6://view completed
                        taskManager.viewCompletedTasks();
                        break;
                    case 7://view statistics
                        taskManager.showStatistics();
                        break;
                }
//                Thread.sleep(2000);

            } catch ( InputMismatchException e) {
                scan.nextLine();
                System.out.println("Enter an Integer!");
            }catch ( NoSuchElementException e) {
                System.out.println(" some issue with the scanner probably.");
                break;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        scan.close();
        System.out.println("Thanks for using the task scheduler!");
    }
}