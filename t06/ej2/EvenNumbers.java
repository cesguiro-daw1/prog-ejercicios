import java.util.List;

public class EvenNumbers {

    static List<Integer> evenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(number -> number % 2 == 0)
                .toList();
    }

    static void main() {
        IO.println(evenNumbers(List.of(1, 2, 3, 4, 5, 6)));
        IO.println(evenNumbers(List.of()));
    }
}
