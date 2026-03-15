package module2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("src","students.txt");
        List<Student> students = new ArrayList<>();

        List<String> lines = Files.readAllLines(path);
        for (String line : lines) {
            String[] parts = line.split(";");
            String studentName = parts[0];
            List<Book> books = new ArrayList<>();
            for (int i = 1; i < parts.length; i++) {
                String[] bookData = parts[i].split(",");
                String title = bookData[0];
                String author = bookData[1];
                int pages = Integer.parseInt(bookData[2]);
                int year = Integer.parseInt(bookData[3]);
                books.add(new Book(title, author, pages, year));
            }
            students.add(new Student(studentName, books));
        }
        processStudents(students);
    }

    private static void processStudents(List<Student> students) {
        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted((b1, b2) -> Integer.compare(b1.getPages(), b2.getPages()))
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Такая книга отсутствует")
                );
    }
}
