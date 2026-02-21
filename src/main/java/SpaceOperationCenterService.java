import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SpaceOperationCenterService {
    private final ConstellationRepository repository;

    @Autowired
    public SpaceOperationCenterService(ConstellationRepository repository) {
        this.repository = repository;
    }

    public void createAndSaveConstellation(String name) {
        if (repository.exists(name)) {
            System.out.println("Группировка с именем " + name + " уже существует.");
            return;
        }
        SatelliteConstellation constellation = new SatelliteConstellation(name);
        repository.save(name, constellation);
        System.out.println("Создана спутниковая группировка: " + name);
        System.out.println("Сохранена группировка: " + name);
    }

    public void addSatelliteToConstellation(String constellationName, Satellite satellite) {
        SatelliteConstellation constellation = repository.findByName(constellationName);
        if (constellation == null) {
            System.out.println("Группировка " + constellationName + " не найдена.");
            return;
        }
        constellation.addSatellite(satellite);
        System.out.println("Добавлен спутник " + satellite.getName() + " в группировку " + constellationName);
    }

    public void executeConstellationMission(String constellationName) {
        SatelliteConstellation constellation = repository.findByName(constellationName);
        if (constellation == null) {
            System.out.println("Группировка " + constellationName + " не найдена.");
            return;
        }
        System.out.println("=== ВЫПОЛНЕНИЕ МИССИЙ ДЛЯ ГРУППИРОВКИ: " + constellationName + " ===");
        constellation.executeAllMissions();
    }

    public void activateAllSatellites(String constellationName) {
        SatelliteConstellation constellation = repository.findByName(constellationName);
        if (constellation == null) {
            System.out.println("Группировка " + constellationName + " не найдена.");
            return;
        }
        System.out.println("=== АКТИВАЦИЯ СПУТНИКОВ В ГРУППИРОВКЕ: " + constellationName + " ===");
        for (Satellite sat : constellation.getSatellites()) {
            boolean activated = sat.activate();
            if (activated) {
                System.out.println("✅ " + sat.getName() + ": Активация успешна");
            } else {
                System.out.println("❌ " + sat.getName() + ": Ошибка активации (заряд: " + String.format("%.0f", sat.getBatteryLevel() * 100) + "%)");
            }
        }
    }

    public void showConstellationStatus(String constellationName) {
        SatelliteConstellation constellation = repository.findByName(constellationName);
        if (constellation == null) {
            System.out.println("Группировка " + constellationName + " не найдена.");
            return;
        }
        System.out.println("=== СТАТУС ГРУППИРОВКИ: " + constellationName + " ===");
        System.out.println("Количество спутников: " + constellation.getSatellites().size());
        for (Satellite sat : constellation.getSatellites()) {
            System.out.println(sat.getName() + ": " + sat.getState() + ", " + sat.getEnergy());
        }
    }

    public void printAllConstellations() {
        System.out.println("Все группировки в репозитории:");
        System.out.println(repository.findAll());
    }
}