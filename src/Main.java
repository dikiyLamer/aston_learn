import aston.learn.second.Book;
import aston.learn.second.Student;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        Path path = Paths.get("students.json");
        ObjectMapper mapper = new ObjectMapper();
        List<Student> students;

        try {
            students = mapper.readValue(
                    path.toFile(),
                    new TypeReference<List<Student>>() {}
            );
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        students.stream()
                .peek(System.out::println)
                .flatMap(s -> s.getBooks().stream())
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(b -> b.getYear() > 2000)
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println(
                                "Год выпуска найденной книги: " + year),
                        ()  -> System.out.println("Такая книга отсутствует")
                );
    }
}
