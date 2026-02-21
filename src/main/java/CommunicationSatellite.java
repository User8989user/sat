class CommunicationSatellite extends Satellite {
    private double bandwidth; // Полоса пропускания в Мбит/с

    public CommunicationSatellite(String name, double batteryLevel, double bandwidth) {
        super(name, batteryLevel);
        this.bandwidth = bandwidth;
    }

    public double getBandwidth() {
        return bandwidth;
    }

    @Override
    protected void performMission() {
        if (isActive()) {
            System.out.printf("%s: Передача данных со скоростью %.1f Мбит/с%n", 
                    getName(), bandwidth);
            sendData(bandwidth);
            consumeBattery(0.05);
        } else {
            System.out.printf("%s: Не может выполнить передачу данных - не активен%n", getName());
        }
    }

    public void sendData(double dataAmount) {
        if (isActive()) {
            System.out.printf("%s: Отправил %.1f Мбит данных!%n", getName(), dataAmount);
        }
    }

    @Override
    public String toString() {
        String batteryPercent = String.format("%.0f", getBatteryLevel() * 100);
        return String.format("CommunicationSatellite{bandwidth=%.1f, name='%s', isActive=%s, batteryLevel=%s%%}",
                bandwidth, getName(), isActive(), batteryPercent);
    }
}