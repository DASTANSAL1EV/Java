package day12;

import java.util.List;
import java.util.ArrayList;

public class TaskList {
    private final List<String> tasks = new ArrayList<>();

    public void add(String task) { tasks.add(task); }

    public boolean removeByIndex(int index) {
        if (index < 0 || index >= tasks.size()) return false;
        tasks.remove(index);
        return true;
    }

    public boolean removeByValue(String task) { return tasks.remove(task); }
    public int find(String task) { return tasks.indexOf(task); }

    public void print() {
        if (tasks.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public static void main(String[] args) {
        TaskList list = new TaskList();
        list.add("Купить хлеб");
        list.add("Выучить Java");
        list.add("Позвонить маме");
        list.print();
        list.removeByIndex(0);
        list.removeByValue("Позвонить маме");
        System.out.println("Индекс: " + list.find("Выучить Java"));
        list.print();
    }
}
