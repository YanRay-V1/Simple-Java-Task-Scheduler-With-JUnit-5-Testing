# Simple-Java-Task-Scheduler-with-JUnit-5-Testing
a Console-Based Task Scheduler.

# how to use:
after download, just run the Main.java class.

# Data structures used:
 - used priority queue for pending tasks, as those are important to be ordered by both Priority and creation time, which priority queue helps accomplish, while keeping a relatively good level of complexity O(log N).
 - used hash map for the tasks, for fast look up and searching of O(1).
 - used ArrayList for both storing a list for completed tasks and cancelled tasks, allows for faster retreival of .size method information of O(1), and used to retreive and display entire list of completed tasks.
