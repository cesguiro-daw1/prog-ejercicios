public class ElectricCar extends Vehicle {

    private int batteryCapacity;

    public ElectricCar(String licensePlate, String model, int batteryCapacity) {
        super(licensePlate, model);
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public String toString() {
        return super.toString() + ", Batería=" + batteryCapacity + " kWh";
    }
}
