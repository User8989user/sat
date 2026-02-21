public class SatelliteSystem {
    public static void main(String[] args) {
        System.out.println("ЗАПУСК СИСТЕМЫ УПРАВЛЕНИЯ СПУТНИКОВОЙ ГРУППИРОВКОЙ");
        System.out.println("=".repeat(60));
        
        System.out.println("СОЗДАНИЕ СПЕЦИАЛИЗИРОВАННЫХ СПУТНИКОВ:");
        System.out.println("-".repeat(45));
        
        // Создание спутников связи
        CommunicationSatellite comSat1 = new CommunicationSatellite("Связь-1", 0.85, 500.0);
        CommunicationSatellite comSat2 = new CommunicationSatellite("Связь-2", 0.75, 1000.0);
        
        // Создание спутников ДЗЗ
        ImagingSatellite imgSat1 = new ImagingSatellite("ДЗЗ-1", 0.92, 2.5);
        ImagingSatellite imgSat2 = new ImagingSatellite("ДЗЗ-2", 0.45, 1.0);
        ImagingSatellite imgSat3 = new ImagingSatellite("ДЗЗ-3", 0.15, 0.5);
        
        // Вывод информации о созданных спутниках
        System.out.printf("Создан спутник: %s (заряд: %.0f%%)%n", 
                comSat1.getName(), comSat1.getBatteryLevel() * 100);
        System.out.printf("Создан спутник: %s (заряд: %.0f%%)%n", 
                comSat2.getName(), comSat2.getBatteryLevel() * 100);
        System.out.printf("Создан спутник: %s (заряд: %.0f%%)%n", 
                imgSat1.getName(), imgSat1.getBatteryLevel() * 100);
        System.out.printf("Создан спутник: %s (заряд: %.0f%%)%n", 
                imgSat2.getName(), imgSat2.getBatteryLevel() * 100);
        System.out.printf("Создан спутник: %s (заряд: %.0f%%)%n", 
                imgSat3.getName(), imgSat3.getBatteryLevel() * 100);
        
        System.out.println("-".repeat(45));
        
        // Создание спутниковой группировки
        SatelliteConstellation constellation = new SatelliteConstellation("RU Basic");
        System.out.println("-".repeat(45));
        System.out.printf("Создана спутниковая группировка: %s%n", constellation.getConstellationName());
        
        System.out.println("ФОРМИРОВАНИЕ ГРУППИРОВКИ:");
        System.out.println("-".repeat(35));
        
        // Добавление спутников в группировку
        constellation.addSatellite(comSat1);
        constellation.addSatellite(comSat2);
        constellation.addSatellite(imgSat1);
        constellation.addSatellite(imgSat2);
        constellation.addSatellite(imgSat3);
        
        System.out.println("-".repeat(35));
        
        // Вывод списка спутников
        System.out.println(constellation.getSatellites());
        System.out.println("-".repeat(35));
        
        System.out.println("АКТИВАЦИЯ СПУТНИКОВ:");
        System.out.println("-".repeat(25));
        
        // Активация всех спутников
        for (Satellite sat : constellation.getSatellites()) {
            boolean activated = sat.activate();
            if (activated) {
                System.out.printf(" %s: Активация успешна%n", sat.getName());
            } else {
                System.out.printf(" %s: Ошибка активации (заряд: %.0f%%)%n", 
                        sat.getName(), sat.getBatteryLevel() * 100);
            }
        }
        
        System.out.println();
        
        // Выполнение миссий группировки
        constellation.executeAllMissions();
        
        System.out.println();
        
        // Вывод итогового состояния спутников
        System.out.println("ИТОГОВОЕ СОСТОЯНИЕ СПУТНИКОВ:");
        System.out.println("-".repeat(35));
        for (Satellite sat : constellation.getSatellites()) {
            System.out.println(sat);
        }
    }
}