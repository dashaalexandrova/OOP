package com.fileanalyzer.service;

import com.fileanalyzer.model.BuildingRecord;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvParser implements FileParser {

    @Override
    public List<BuildingRecord> parse(String filePath) {
        List<BuildingRecord> records = new ArrayList<>();

        //System.out.println("Начинаю парсинг CSV файла: " + filePath);

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;
            boolean isHeader = true;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Пропуск пустых строк
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Пропускаем заголовок (первую строку)
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                //
                String[] parts = line.split(";");

                // Проверяем, что есть все 4 части
                if (parts.length < 4) {
                    //System.out.println("Пропускаю строку " + lineNumber + ": недостаточно данных");
                    continue;
                }

                try {
                    // Извлекаем данны
                    String city = parts[0].trim().replace("\"", "");
                    String street = parts[1].trim().replace("\"", "");
                    String house = parts[2].trim().replace("\"", "");

                    // Собираем полный адрес: улица + дом
                    String address = street + ", д. " + house;

                    int floor = Integer.parseInt(parts[3].trim().replace("\"", ""));

                    // Создаем запись
                    BuildingRecord record = new BuildingRecord(city, address, floor);
                    records.add(record);

                    // Для отладки:
                    // System.out.println("Добавлена запись: " + record);

                } catch (NumberFormatException e) {
                    //System.out.println("Пропускаю строку " + lineNumber + ": неверный формат числа для этажа");
                } catch (IllegalArgumentException e) {
                    //System.out.println("Пропускаю строку " + lineNumber + ": " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
            e.printStackTrace();
        }

        //System.out.println("Парсинг завершен. Прочитано записей: " + records.size());
        return records;
    }
}