//package taskscheduler;
//
//import java.util.InputMismatchException;
//import java.util.NoSuchElementException;
//import java.util.Scanner;
//
//public class oldMain {
//    public static void main(String[] args) {
//        int choice = 0;
//        var scan = new Scanner(System.in);
//        TaskScheduler.init(scan);
//        while (choice != 8) {
//            try{
//                System.out.println("------------------------------------");
//                choice = 0;
//                System.out.println("""
//                        1. Add a task
//                        2. View pending tasks
//                        3. Complete the next task
//                        4. Cancel a task
//                        5. Search for a task
//                        6. View completed tasks
//                        7. View task statistics
//                        8. Exit
//                        """);
//                System.out.print("Enter your choice: ");
//                choice = scan.nextInt();
//                scan.nextLine();
//                System.out.println();
//                if(choice < 1 || choice > 8) {
//                    System.out.println("Enter a Valid choice!");
//                    continue;
//                }
//
//                switch (choice) {
//                    case 1:
//
//                        TaskScheduler.addTask();
//                        break;
//                    case 2:
//                        TaskScheduler.viewPendingTasks();
//                        break;
//                    case 3:
//                        TaskScheduler.completeNextTask();
//                        break;
//                    case 4:
//                        TaskScheduler.cancelTask();
//                        break;
//                    case 5:
//                        TaskScheduler.searchTask();
//                        break;
//                    case 6:
//                        TaskScheduler.viewCompletedTasks();
//                        break;
//                    case 7:
//                        TaskScheduler.showStatistics();
//                        break;
//                }
//
//            } catch ( InputMismatchException e) {
//                scan.nextLine();
//                System.out.println("Enter an Integer!");
//            }catch ( NoSuchElementException e) {
//                System.out.println(" some issue with the scanner probably.");
//                e.printStackTrace();
//                break;
//            } catch (Exception e) {
//                e.printStackTrace();
//                break;
//            }
//        }
//        scan.close();
//
//    }
//}
