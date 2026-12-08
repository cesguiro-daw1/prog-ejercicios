import java.util.List;
import java.util.Optional;

public class FirstGreater {

    static Optional<Integer> firstGreaterThan(List<Integer> numbers, int threshold) {
        return numbers.stream()
                .filter(number -> number > threshold)
                .findFirst();
    }

    static void main() {
        IO.println(firstGreaterThan(List.of(3, 8, 5, 10), 4));
        IO.println(firstGreaterThan(List.of(3, 8, 5, 10), 20));
        IO.println(firstGreaterThan(List.of(), 4));
    }
}
