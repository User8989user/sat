public class EnergySystem implements IEnergySystem {
    private double batteryLevel;

    public EnergySystem(double initialLevel) {
        this.batteryLevel = Math.max(0, Math.min(1, initialLevel));
    }

    @Override
    public void consume(double amount) {
        batteryLevel = Math.max(0, batteryLevel - amount);
    }

    @Override
    public double getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public String toString() {
        return String.format("EnergySystem{batteryLevel=%.2f}", batteryLevel);
    }
}