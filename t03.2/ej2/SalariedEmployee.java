public class SalariedEmployee extends Employee {

    private double baseSalary;

    public SalariedEmployee(String name, double baseSalary) {
        super(name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double getSalary() {
        return baseSalary;
    }
}
