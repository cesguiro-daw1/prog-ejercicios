public class Main {

    static void main() {
        Vehicle first = new Vehicle("1234ABC", "Ibiza");
        Vehicle second = new Vehicle("1234ABC", "León");

        IO.println("¿Son iguales? " + first.equals(second));

        ElectricCar car = new ElectricCar("5678DEF", "Born", 58);
        IO.println(car);
    }
}
