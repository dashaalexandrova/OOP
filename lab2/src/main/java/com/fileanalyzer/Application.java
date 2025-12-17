package com.fileanalyzer;

import com.fileanalyzer.service.*;
import com.fileanalyzer.model.BuildingRecord;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Application {
    public static void application() {

    }

    private final CsvParser csvParser;
    private final XmlParser xmlParser;
    private final DataAnalyzer dataAnalyzer;
    private final StatisticsPrinter statisticsPrinter;

    // КОНСТРУКТОР
    public Application() {
        this.csvParser = new CsvParser();
        this.xmlParser = new XmlParser();
        this.dataAnalyzer = new DataAnalyzer();
        this.statisticsPrinter = new StatisticsPrinter();
    }

    public void processFile(String filePath) {
        // НАЧАЛО ИЗМЕРЕНИЯ ВРЕМЕНИ
        long startTime = System.currentTimeMillis();

        // ВЫБИРАЕМ ПАРСЕР
        List<BuildingRecord> records;

        if (filePath.endsWith(".csv")) {
            records = csvParser.parse(filePath);
        } else { // Только .xml остаётся
            records = xmlParser.parse(filePath);
        }

        // АНАЛИЗ
        Map<BuildingRecord, Integer> duplicates = dataAnalyzer.findDuplicates(records);
        Map<String, int[]> cityStats = dataAnalyzer.analyzeByCity(records);

        // КОНЕЦ ИЗМЕРЕНИЯ ВРЕМЕНИ
        long endTime = System.currentTimeMillis();
        double elapsedSeconds = (endTime - startTime) / 1000.0;

        //ВЫВОД
        statisticsPrinter.printDuplicates(duplicates);
        statisticsPrinter.printCityStatistics(cityStats);

        // ВЫВОД ВРЕМЕНИ ОБРАБОТКИ
        statisticsPrinter.printProcessingTime(elapsedSeconds);
    }

    // 4. ГЛАВНЫЙ МЕТОД РАБОТЫ ПРОГРАММЫ
    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\nВведите путь к файлу (q - выход): ");
            String input = scanner.nextLine().trim();

            if (input.equals("q")) {
                break;
            }

            if (!input.isEmpty()) {
                processFile(input);  // ВСЯ ОБРАБОТКА
            }
        }

        scanner.close();
    }


}