abstract class Satellite {
    private String name;
    private boolean isActive;
    private double batteryLevel; // от 0.0 до 1.0 (0% до 100%)

    public Satellite(String name, double batteryLevel) {
        this.name = name;
        this.batteryLevel = batteryLevel;
        this.isActive = false;
    }

    // Метод включения спутника
    public boolean activate() {
        if (batteryLevel > 0.2) {
            isActive = true;
            return true;
        }
        return false;
    }

    // Метод выключения спутника
    public void deactivate() {
        if (isActive) {
            isActive = false;
        }
    }

    // Метод потребления энергии
    protected void consumeBattery(double amount) {
        batteryLevel -= amount;
        if (batteryLevel < 0) {
            batteryLevel = 0;
        }
        
        // Если энергия критически низкая - выключаем спутник
        if (batteryLevel < 0.2) {
            deactivate();
        }
    }

    // Абстрактный метод выполнения миссии (protected - доступен только наследникам)
    protected abstract void performMission();

    // Геттеры
    public String getName() {
        return name;
    }

    public boolean isActive() {
        return isActive;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public String toString() {
        String batteryPercent = String.format("%.0f", batteryLevel * 100);
        return String.format("Satellite{name='%s', isActive=%s, batteryLevel=%s%%}",
                name, isActive, batteryPercent);
    }
}