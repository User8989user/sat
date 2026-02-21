import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@ToString
public class SatelliteConstellation {
    private final String constellationName;
    private final List<Satellite> satellites = new ArrayList<>();

    public SatelliteConstellation(String constellationName) {
        this.constellationName = constellationName;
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
        satellites.forEach(Satellite::performMission);
    }

    public List<Satellite> getSatellites() {
        return new ArrayList<>(satellites);
    }
}