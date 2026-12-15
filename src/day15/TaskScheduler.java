package day15;

import java.util.Comparator;
import java.util.PriorityQueue;

public class TaskScheduler {

    record Task(String name, int priority) {}   // Java 16+

    public static void main(String[] args) {
        PriorityQueue<Task> queue = new PriorityQueue<>(
                Comparator.comparingInt(Task::priority).reversed()
        );

        queue.offer(new Task("Покурить", 1));
        queue.offer(new Task("Починить баг на проде", 10));
        queue.offer(new Task("Код-ревью", 5));

        while (!queue.isEmpty()) {
            Task t = queue.poll();
            System.out.println(t.priority() + " — " + t.name());
        }
        // 10 — ..., 5 — ..., 1 — ...
    }
}
