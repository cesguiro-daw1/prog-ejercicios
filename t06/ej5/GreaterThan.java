import java.util.List;

public class GreaterThan {

    static long countGreaterThan(List<Integer> numbers, int limit) {
        return numbers.stream()
                .filter(number -> number > limit)
                .count();
    }

    static void main() {
        IO.println(countGreaterThan(List.of(3, 8, 5, 10), 5));
        IO.println(countGreaterThan(List.of(), 5));
    }
}
