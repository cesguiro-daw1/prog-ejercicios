public class CommissionEmployee extends Employee {

    private int salesMade;
    private double commissionPerSale;

    public CommissionEmployee(String name, int salesMade, double commissionPerSale) {
        super(name);
        this.salesMade = salesMade;
        this.commissionPerSale = commissionPerSale;
    }

    @Override
    public double getSalary() {
        return salesMade * commissionPerSale;
    }
}
