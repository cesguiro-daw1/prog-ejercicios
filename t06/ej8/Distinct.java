import java.util.List;

public class Distinct {

    static List<Integer> withoutDuplicates(List<Integer> numbers) {
        return numbers.stream()
                .distinct()
                .toList();
    }

    static void main() {
        IO.println(withoutDuplicates(List.of(3, 1, 3, 2, 1)));
        IO.println(withoutDuplicates(List.of()));
    }
}
