abstract class Satellite {
    private String name;
    protected ISatelliteState state;
    protected IEnergySystem energy;

    public Satellite(String name, double batteryLevel) {
        this(name, batteryLevel, new SatelliteState(), new EnergySystem(batteryLevel));
    }

    public Satellite(String name, double batteryLevel, ISatelliteState state, IEnergySystem energy) {
        this.name = name;
        this.state = state;
        this.energy = energy;
    }

    public boolean activate() {
        if (energy.getBatteryLevel() > 0.2) {
            state.activate();
            return true;
        }
        return false;
    }

    public void deactivate() {
        state.deactivate();
    }

    protected void consumeBattery(double amount) {
        energy.consume(amount);
        if (energy.getBatteryLevel() < 0.2) {
            state.deactivate();
        }
    }

    protected abstract void performMission();

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return state.isActive();
    }

    public double getBatteryLevel() {
        return energy.getBatteryLevel();
    }

    public ISatelliteState getState() {
        return state;
    }

    public IEnergySystem getEnergy() {
        return energy;
    }

    @Override
    public String toString() {
        return String.format("Satellite{name='%s', state=%s, energy=%s}",
                name, state, energy);
    }
}