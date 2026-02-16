public class EnergySystem {
    private double batteryLevel; 

    public EnergySystem(double initialLevel) {
        this.batteryLevel = Math.max(0, Math.min(1, initialLevel));
    }

    public void consume(double amount) {
        batteryLevel = Math.max(0, batteryLevel - amount);
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }
}