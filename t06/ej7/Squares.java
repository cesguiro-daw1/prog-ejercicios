import java.util.List;

public class Squares {

    static List<Integer> squares(List<Integer> numbers) {
        return numbers.stream()
                .map(number -> number * number)
                .toList();
    }

    static void main() {
        IO.println(squares(List.of(1, 2, 3)));
        IO.println(squares(List.of()));
    }
}
