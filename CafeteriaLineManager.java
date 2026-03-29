import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class CafeteriaLineManager {

    public static void main(String[] args) {
        Deque<String> queue = new ArrayDeque<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Cafeteria Line Manager ===");
        printHelp();

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                continue;
            }

            String[] parts = input.split(" ", 2);
            String command = parts[0].toUpperCase();

            switch (command) {
                case "JOIN":
                    if (parts.length < 2 || parts[1].trim().isEmpty()) {
                        System.out.println("Usage: JOIN <name>");
                    } else {
                        join(queue, parts[1].trim());
                    }
                    break;

                case "SERVE":
                    serve(queue);
                    break;

                case "LEAVE":
                    if (parts.length < 2 || parts[1].trim().isEmpty()) {
                        System.out.println("Usage: LEAVE <name>");
                    } else {
                        leave(queue, parts[1].trim());
                    }
                    break;

                case "SHOW":
                    show(queue);
                    break;

                case "SIZE":
                    System.out.println("Current queue size: " + queue.size());
                    break;

                case "TIMING":
                    runTimingExperiment();
                    break;

                case "HELP":
                    printHelp();
                    break;

                case "EXIT":
                    System.out.println("Closing Cafeteria Line Manager.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Unknown command. Type HELP to see available commands.");
            }
        }
    }

    public static void join(Deque<String> queue, String name) {
        queue.addLast(name);
        System.out.println(name + " has joined the queue.");
    }

    public static void serve(Deque<String> queue) {
        if (queue.isEmpty()) {
            System.out.println("The queue is empty. No one to serve.");
        } else {
            String served = queue.pollFirst();
            System.out.println(served + " has been served.");
        }
    }

    public static void leave(Deque<String> queue, String name) {
        boolean removed = queue.remove(name);
        if (removed) {
            System.out.println(name + " has left the queue.");
        } else {
            System.out.println(name + " was not found in the queue.");
        }
    }

    public static void show(Deque<String> queue) {
        if (queue.isEmpty()) {
            System.out.println("The queue is empty.");
        } else {
            System.out.println("Current queue:");
            int position = 1;
            for (String student : queue) {
                System.out.println(position + ". " + student);
                position++;
            }
        }
    }

    public static void printHelp() {
        System.out.println("Commands:");
        System.out.println("  JOIN <name>   - add a student to the end of the queue");
        System.out.println("  SERVE         - serve the student at the front of the queue");
        System.out.println("  LEAVE <name>  - remove a student from the queue by name");
        System.out.println("  SHOW          - display the current queue");
        System.out.println("  SIZE          - show the number of students in the queue");
        System.out.println("  TIMING        - run a small timing experiment");
        System.out.println("  HELP          - show this help menu again");
        System.out.println("  EXIT          - exit the program");
    }

    public static void runTimingExperiment() {
        final int N = 10_000;
        final int RUNS = 5;

        System.out.println("Running timing experiment: N = " + N + ", runs = " + RUNS + " ...");

        long total = 0L;

        for (int r = 1; r <= RUNS; r++) {
            Deque<String> q = new ArrayDeque<>();
            long start = System.nanoTime();
            for (int i = 0; i < N; i++) {
                q.addLast("Student" + i);
            }
            long end = System.nanoTime();
            long elapsed = end - start;
            total += elapsed;
            System.out.println("Run " + r + ": " + elapsed + " ns");
        }

        long average = total / RUNS;
        System.out.println("Average time for adding " + N + " elements: " + average + " ns");
    }
}