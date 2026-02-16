abstract class Satellite {
    private String name;
    protected SatelliteState state;
    protected EnergySystem energy;

    public Satellite(String name, double batteryLevel) {
        this.name = name;
        this.state = new SatelliteState();
        this.energy = new EnergySystem(batteryLevel);
    }

    // Включение спутника с проверкой заряда
    public boolean activate() {
        if (energy.getBatteryLevel() > 0.2) {
            state.activate();
            return true;
        }
        return false;
    }

    // Выключение спутника
    public void deactivate() {
        state.deactivate();
    }

    // Потребление энергии с автоматической деактивацией при низком заряде
    protected void consumeBattery(double amount) {
        energy.consume(amount);
        if (energy.getBatteryLevel() < 0.2) {
            state.deactivate();
        }
    }

    // Абстрактный метод выполнения миссии
    protected abstract void performMission();

    // Геттеры делегируют вызовы композитным объектам
    public String getName() {
        return name;
    }

    public boolean isActive() {
        return state.isActive();
    }

    public double getBatteryLevel() {
        return energy.getBatteryLevel();
    }

    @Override
    public String toString() {
        String batteryPercent = String.format("%.0f", getBatteryLevel() * 100);
        return String.format("Satellite{name='%s', isActive=%s, batteryLevel=%s%%}",
                name, isActive(), batteryPercent);
    }
}