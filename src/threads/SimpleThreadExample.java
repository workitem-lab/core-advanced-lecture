package threads;

/*
 * about this source repository:
 * This project is part of a larger collection of work items/labs.
 * See the main repository for the full project's documentation.
 * https://github.com/workitem-lab/notes.git
 * java/Java core advanced lecture.md
 */
public class SimpleThreadExample {
    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            System.out.println("Running thread : " + Thread.currentThread().getName());
        });
        thread.start();
        System.out.println("Main thread finished");
    }
}