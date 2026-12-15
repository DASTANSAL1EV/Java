package day15;

import java.util.ArrayDeque;
import java.util.Queue;

public class PrintQueue {
    public static void main(String[] args) {
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("report.pdf");
        queue.offer("photo.png");
        queue.offer("contract.docx");

        while (!queue.isEmpty()) {
            String job = queue.poll();
            System.out.println("Печатаю: " + job);
        }
    }
}
