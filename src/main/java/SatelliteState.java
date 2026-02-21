public class SatelliteState implements ISatelliteState {
    private boolean isActive;

    public SatelliteState() {
        this.isActive = false;
    }

    @Override
    public void activate() {
        isActive = true;
    }

    @Override
    public void deactivate() {
        isActive = false;
    }

    @Override
    public boolean isActive() {
        return isActive;
    }

    @Override
    public String toString() {
        return String.format("SatelliteState{isActive=%s, statusMessage='%s'}",
                isActive, isActive ? "Активен" : "Не активирован");
    }
}