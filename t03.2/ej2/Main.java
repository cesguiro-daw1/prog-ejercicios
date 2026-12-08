public class Main {

    static void main() {
        Employee[] employees = {
                new SalariedEmployee("Ana", 1800),
                new CommissionEmployee("Luis", 40, 35)
        };

        for (Employee employee : employees) {
            IO.println(employee.getName() + ": " + employee.getSalary() + " €");
        }
    }
}
