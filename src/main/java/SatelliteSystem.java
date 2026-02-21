import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SatelliteSystem {
    public static void main(String[] args) {
        System.out.println("ЗАПУСК СИСТЕМЫ УПРАВЛЕНИЯ СПУТНИКОВОЙ ГРУППИРОВКОЙ");
        System.out.println("=".repeat(60));

        ConfigurableApplicationContext context = SpringApplication.run(SatelliteSystem.class, args);

        ConstellationRepository repository = context.getBean(ConstellationRepository.class);
        SpaceOperationCenterService service = context.getBean(SpaceOperationCenterService.class);

        System.out.println("СОЗДАНИЕ СПЕЦИАЛИЗИРОВАННЫХ СПУТНИКОВ:");
        System.out.println("-".repeat(45));

        CommunicationSatellite comSat1 = new CommunicationSatellite("Связь-1", 0.85, 500.0);
        CommunicationSatellite comSat2 = new CommunicationSatellite("Связь-2", 0.75, 1000.0);
        ImagingSatellite imgSat1 = new ImagingSatellite("ДЗЗ-1", 0.92, 2.5);
        ImagingSatellite imgSat2 = new ImagingSatellite("ДЗЗ-2", 0.45, 1.0);
        ImagingSatellite imgSat3 = new ImagingSatellite("ДЗЗ-3", 0.15, 0.5);

        System.out.printf("Создан спутник: %s (%.2f)%n", comSat1.getName(), comSat1.getBatteryLevel());
        System.out.printf("Создан спутник: %s (%.2f)%n", comSat2.getName(), comSat2.getBatteryLevel());
        System.out.printf("Создан спутник: %s (%.2f)%n", imgSat1.getName(), imgSat1.getBatteryLevel());
        System.out.printf("Создан спутник: %s (%.2f)%n", imgSat2.getName(), imgSat2.getBatteryLevel());
        System.out.printf("Создан спутник: %s (%.2f)%n", imgSat3.getName(), imgSat3.getBatteryLevel());

        System.out.println("-".repeat(45));

        service.createAndSaveConstellation("Орбита-1");
        service.createAndSaveConstellation("Орбита-2");
        System.out.println("-".repeat(45));

        System.out.println("📡 ДОБАВЛЕНИЕ СПУТНИКОВ:");
        service.addSatelliteToConstellation("Орбита-1", comSat1);
        service.addSatelliteToConstellation("Орбита-1", imgSat1);
        service.addSatelliteToConstellation("Орбита-1", imgSat2);
        service.addSatelliteToConstellation("Орбита-2", comSat2);
        service.addSatelliteToConstellation("Орбита-2", imgSat3);
        System.out.println("-".repeat(45));

        service.activateAllSatellites("Орбита-1");
        service.executeConstellationMission("Орбита-1");
        service.showConstellationStatus("Орбита-1");

        service.printAllConstellations();

        context.close();
    }
}