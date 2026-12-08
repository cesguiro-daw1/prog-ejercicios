import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class HeroReports {

    record Hero(String name, String heroClass, int power) {}

    static int totalPower(List<Hero> heroes) {
        return heroes.stream()
                .mapToInt(Hero::power)
                .sum();
    }

    static boolean hasPowerAtLeast(List<Hero> heroes, int power) {
        return heroes.stream()
                .anyMatch(hero -> hero.power() >= power);
    }

    static Optional<Hero> strongest(List<Hero> heroes) {
        return heroes.stream()
                .max(Comparator.comparingInt(Hero::power));
    }

    // groupingBy no garantiza el orden de las claves: un TreeMap las ordena alfabéticamente.
    static Map<String, List<Hero>> byClass(List<Hero> heroes) {
        Map<String, List<Hero>> groups = heroes.stream()
                .collect(Collectors.groupingBy(Hero::heroClass));
        return new TreeMap<>(groups);
    }

    static void report(List<Hero> heroes) {
        IO.println("Poder total: " + totalPower(heroes));
        IO.println("¿Alguno con 90 o más? " + hasPowerAtLeast(heroes, 90));
        IO.println("El más poderoso: " + strongest(heroes));
        IO.println("Por clase: " + byClass(heroes));
    }

    static void main() {
        report(List.of(
                new Hero("Ada", "Maga", 80),
                new Hero("Leo", "Guerrero", 60),
                new Hero("Eva", "Maga", 90)
        ));
        report(List.of());
    }
}
