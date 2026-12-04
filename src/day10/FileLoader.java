package day10;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileLoader {
    public static void load(String path, Library library) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            int loaded = 0;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 2) {
                    library.addBook(new Book(parts[0].trim(), parts[1].trim()));
                    loaded++;
                }
            }
            System.out.println("Загружено книг из файла: " + loaded);
        } catch (FileNotFoundException e) {
            System.out.println("Файл " + path + " не найден, начинаем с пустой библиотеки");
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }
}
