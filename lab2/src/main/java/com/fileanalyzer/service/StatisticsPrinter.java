package com.fileanalyzer.service;

import com.fileanalyzer.model.BuildingRecord;
import java.util.Map;

public class StatisticsPrinter {

    public StatisticsPrinter() {

    }

    /**
     * duplicates (запись -> количество)
     */
    public void printDuplicates(Map<BuildingRecord, Integer> duplicates) {


        if (duplicates.isEmpty()) {
            System.out.println(" Дубликатов не найдено");
            return;
        }

        System.out.print("\nДублирующиеся записи:");
        System.out.printf("\n%-30s %-40s %-10s %s%n",
                "ГОРОД", "АДРЕС", "ЭТАЖИ", "КОЛ-ВО");

        for (Map.Entry<BuildingRecord, Integer> entry : duplicates.entrySet()) {
            BuildingRecord record = entry.getKey();
            int count = entry.getValue();

            System.out.printf("%-30s %-40s %-10d %d раз(а)%n",
                    record.getCity(),
                    record.getAddress(),
                    record.getFloors(),
                    count);
        }

        int totalDuplicates = duplicates.values().stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("\n Всего дублирующихся записей: " + totalDuplicates);
    }


    public void printCityStatistics(Map<String, int[]> cityStats) {

        if (cityStats.isEmpty()) {
            System.out.println("Нет данных");
            return;
        }

        for (Map.Entry<String, int[]> entry : cityStats.entrySet()) {
            String city = entry.getKey();
            int[] floorsCount = entry.getValue();

            System.out.println("\nГород: " + city);

            int totalBuildings = 0; // колво зданий в городе
            for (int i = 0; i < floorsCount.length; i++) {
                int count = floorsCount[i];
                int floors = i + 1;
                totalBuildings += count;

                if (count > 0) {
                    System.out.printf("   %d-этажных зданий: %d%n", floors, count);
                }
            }

            //System.out.printf("   Всего зданий: %d%n", totalBuildings);
        }
    }


    public void printProcessingTime(double elapsedSeconds) {


        System.out.printf("Файл обработан за: %.3f секунд%n", elapsedSeconds);

    }

}