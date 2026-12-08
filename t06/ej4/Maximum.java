import java.util.List;
import java.util.Optional;

public class Maximum {

    static Optional<Integer> max(List<Integer> numbers) {
        return numbers.stream()
                .max(Integer::compare);
    }

    static void show(List<Integer> numbers) {
        Optional<Integer> result = max(numbers);

        if (result.isPresent()) {
            IO.println(result);
        } else {
            IO.println("No hay máximo: la lista está vacía");
        }
    }

    static void main() {
        show(List.of(4, 9, 2));
        show(List.of());
    }
}
