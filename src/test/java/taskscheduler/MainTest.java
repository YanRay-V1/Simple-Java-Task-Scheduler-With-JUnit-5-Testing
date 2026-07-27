package taskscheduler;

import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.io.*;



import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SerenityJUnit5Extension.class)
class MainTest {
    @Steps()
    private final InputStream originalIn = System.in;
    private final OutputStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUp(){
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Task.resetIdAssigner();
    }

    @AfterEach
    void tearDown(){
        System.setIn(originalIn);
        System.setOut((PrintStream) originalOut);
    }

    @Test
    void addTaskThroughMainTest(){
        String exampleInput = "\n1\nfix login issue\nhigh\n10\n8\n";

        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));

        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Task created successfully.\nTask ID: "));
    }

    @Test
    void addTaskThroughMainWrongDataTypeTest(){
        String exampleInput = "\n1\nfix login issue\nhigh\nten\n8\n";

        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));

        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Enter an Integer!"));
    }


    @Test
    void viewPendingTasksThroughMainTest(){
        String exampleInput = "\n1\nfix login issue\nhigh\n10\n2\n8\n";

        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));

        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Current Pending Tasks: "));
    }


    @Test
    void completeTaskThroughMainTest(){
        String exampleInput = "\n1\nfix login issue\nhigh\n10\n3\n8\n";

        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));

        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Task created successfully.\nTask ID: "));
    }

    @Test
    void completeTaskMainNotFoundTest(){

        assertThrows(NullPointerException.class,() -> {
            String exampleInput = "\n3\n8\n";

            System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));

            Main.main();
        });
    }


    @Test
    void cancelTaskThroughMainTest(){
        String exampleInput = "\n1\nfix login issue\nhigh\n10\n4\n101\n8\n";

        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));

        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Task ID: 101 has been cancelled.\n"));
    }

    @Test
    void cancelTaskThroughMainNotFoundTest(){

        String exampleInput = "4\n100\n8\n";
        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("This Task's ID does not exist."));

    }

    @Test
    void cancelTaskThroughMainWrongDataTypeTest(){

        String exampleInput = "\n1\nfix login issue\nhigh\n10\n4\nhundred and one\n8\n";

        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Please enter a valid numeric task ID."));
    }


    @Test
    void searchTaskThroughMainTest(){
        String exampleInput = "\n1\nfix login issue\nhigh\n10\n5\n101\n8\n";

        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));

        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Task ID: 101, Details: "));
    }

    @Test
    void searchTaskThroughMainNotFoundTest(){

        String exampleInput = "5\n100\n8\n";
        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Task not Found."));

    }

    @Test
    void searchTaskThroughMainWrongDataTypeTest(){

        String exampleInput = "\n1\nfix login issue\nhigh\n10\n5\nhundred and one\n8\n";

        System.setIn(new ByteArrayInputStream(exampleInput.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Please enter a valid numeric task ID."));
    }


    @Test
    void viewCompletedTasksThroughMainTest(){
        String exampleString = "\n1\nfix login issue\nhigh\n10\n3\n6\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("List of completed Task(s): "));
    }

    @Test
    void viewCompletedTasksThroughMainNotFoundTest(){
        String exampleString = "\n1\nfix login issue\nhigh\n10\n6\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("No task(s) have been completed yet."));
    }


    @Test
    void showStatisticsThroughMainTest(){
        String exampleString = "\n1\nfix login issue\nhigh\n10\n7\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Task Statistics:- "));
    }

    @Test
    void showStatisticsThroughMainNotFoundTest(){
        String exampleString = "\n7\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("No tasks have been added to the scheduler yet."));
    }

    @Test
    void showStatisticsThroughMainPENDINGStatusTest(){
        String exampleString = "\n1\nfix login issue\nhigh\n10\n7\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Number of pending tasks: 1. "));
    }

    @Test
    void showStatisticsThroughMainCANCELLEDStatusTest(){
        String exampleString = "\n1\nfix login issue\nhigh\n10\n4\n101\n7\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Number of cancelled tasks: 1."));
    }

    @Test
    void showStatisticsThroughMainCOMPLETEDStatusTest(){
        String exampleString = "\n1\nfix login issue\nhigh\n10\n3\n7\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Number of completed tasks: 1."));
    }

    @Test
    void showStatisticsThroughMainTotalTasksTest(){
        String exampleString = """
                
                1
                fix login issue
                high
                10
                1
                fix signup issue
                low
                15
                1
                fix database issue
                medium
                20
                7
                8
                """;
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Number of total tasks: 3. "));
    }

    @Test
    void showStatisticsThroughMainTotalEstimatedDurationTest(){
        String exampleString = """
                
                1
                fix login issue
                high
                10
                1
                fix signup issue
                low
                15
                1
                fix database issue
                medium
                20
                7
                8
                """;
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Total Estimated Duration of all tasks: 45. "));
    }


    @Test
    void mainChoice8ExitTest(){
        String exampleString = "\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Thanks for using the task scheduler!"));
    }

    @Test
    void mainChoiceUpperBoundaryTest(){
        String exampleString = "\n9\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Enter a Valid choice!"));
    }

    @Test
    void mainChoiceLowerBoundaryTest(){
        String exampleString = "\n0\n8\n";
        System.setIn(new ByteArrayInputStream(exampleString.getBytes()));
        Main.main();
        String output = outContent.toString();
        assertTrue(output.contains("Enter a Valid choice!"));
    }

}