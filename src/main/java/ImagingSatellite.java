class ImagingSatellite extends Satellite {
    private double resolution; // Разрешение в м/пиксель
    private int photosTaken;

    public ImagingSatellite(String name, double batteryLevel, double resolution) {
        super(name, batteryLevel);
        this.resolution = resolution;
        this.photosTaken = 0;
    }

    public double getResolution() {
        return resolution;
    }

    public int getPhotosTaken() {
        return photosTaken;
    }

    @Override
    protected void performMission() {
        if (isActive()) {
            System.out.printf("%s: Съемка территории с разрешением %.1f м/пиксель%n", 
                    getName(), resolution);
            takePhoto();
            consumeBattery(0.08);
        } else {
            System.out.printf("%s: Не может выполнить съемку - не активен%n", getName());
        }
    }

    public void takePhoto() {
        if (isActive()) {
            photosTaken++;
            System.out.printf("%s: Снимок #%d сделан!%n", getName(), photosTaken);
        }
    }

    @Override
    public String toString() {
        String batteryPercent = String.format("%.0f", getBatteryLevel() * 100);
        return String.format("ImagingSatellite{resolution=%.1f, photosTaken=%d, name='%s', isActive=%s, batteryLevel=%s%%}",
                resolution, photosTaken, getName(), isActive(), batteryPercent);
    }
}