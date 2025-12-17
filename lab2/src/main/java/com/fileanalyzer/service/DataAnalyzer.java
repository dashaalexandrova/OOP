package com.fileanalyzer.service;

import com.fileanalyzer.model.BuildingRecord;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataAnalyzer {

    public Map<BuildingRecord, Integer> findDuplicates(List<BuildingRecord> records) {
        //счетчик
        Map<BuildingRecord, Integer> counter = new HashMap<>();

        // считаем
        for (BuildingRecord record : records) {
            if (counter.containsKey(record)) {
                // Уже был - увеличиваем счетчик
                int oldCount = counter.get(record);
                counter.put(record, oldCount + 1);
            } else {
                // Впервые видим - ставим 1
                counter.put(record, 1);
            }
        }

        // 3. Создаем новый Map только для дубликатов
        Map<BuildingRecord, Integer> duplicates = new HashMap<>();
        for (Map.Entry<BuildingRecord, Integer> entry : counter.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.put(entry.getKey(), entry.getValue());
            }
        }

        return duplicates;
    }


    public Map<String, int[]> analyzeByCity(List<BuildingRecord> records) {
        Map<String, int[]> cityStats = new HashMap<>();

        for (BuildingRecord record : records) {
            String city = record.getCity();
            int floors = record.getFloors();

            // Получаем или создаем массив для города
            int[] floorsCount = cityStats.getOrDefault(city, new int[5]);

            if (floors >= 1 && floors <= 5) {
                floorsCount[floors - 1]++;  // -1 потому что индексы с 0
            }

            cityStats.put(city, floorsCount);
        }

        return cityStats;
    }


}