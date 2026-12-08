import java.util.List;

public class SumList {

    // mapToInt(...).sum() trabaja con int y expresa directamente la suma. reduce sirve para
    // cualquier combinación, pero hay que indicar el valor inicial y va creando objetos Integer.
    static int sum(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    static int sumWithReduce(List<Integer> numbers) {
        return numbers.stream()
                .reduce(0, Integer::sum);
    }

    static void main() {
        IO.println(sum(List.of(2, 5, 3)));
        IO.println(sumWithReduce(List.of(2, 5, 3)));
        IO.println(sum(List.of()));
        IO.println(sumWithReduce(List.of()));
    }
}
