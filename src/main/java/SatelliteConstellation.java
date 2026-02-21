import java.util.ArrayList;
import java.util.List;

class SatelliteConstellation {
    private String constellationName;
    private List<Satellite> satellites;

    public SatelliteConstellation(String constellationName) {
        this.constellationName = constellationName;
        this.satellites = new ArrayList<>();
    }

    public void addSatellite(Satellite satellite) {
        satellites.add(satellite);
        System.out.printf("%s добавлен в группировку '%s'%n",
                satellite.getName(), constellationName);
    }

    public void executeAllMissions() {
        System.out.printf("ВЫПОЛНЕНИЕ МИССИЙ ГРУППИРОВКИ %s%n",
                constellationName.toUpperCase());
        System.out.println("=".repeat(50));

        for (Satellite satellite : satellites) {
            satellite.performMission();
        }
    }

    public List<Satellite> getSatellites() {
        return new ArrayList<>(satellites);
    }

    public String getConstellationName() {
        return constellationName;
    }

    @Override
    public String toString() {
        return "SatelliteConstellation{" +
                "constellationName='" + constellationName + '\'' +
                ", satellites=" + satellites +
                '}';
    }
}