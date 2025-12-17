package com.fileanalyzer.service;

import com.fileanalyzer.model.BuildingRecord;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class XmlParser implements FileParser {

    @Override
    public List<BuildingRecord> parse(String filePath) {

        List<BuildingRecord> records = new ArrayList<>();

        try {
            // ПАРСЕР XML
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // ЧИТАЕМ ФАЙЛ
            Document document = builder.parse(new File(filePath));

            // (убираем лишние пробелы, переносы)
            document.getDocumentElement().normalize();

            // ПОЛУЧАЕМ ЭЛЕМЕНТЫ <item>
            NodeList itemList = document.getElementsByTagName("item");

            // ОБРАБАТЫВАЕМ КАЖДЫЙ ЭЛЕМЕНТ
            for (int i = 0; i < itemList.getLength(); i++) {
                Element item = (Element) itemList.item(i);

                // ЧИТАЕМ АТРИБУТЫ, а не дочерние теги
                String city = item.getAttribute("city");
                String street = item.getAttribute("street");
                String house = item.getAttribute("house");

                // Создаем полный адрес
                String address = street + " " + house;
                String floorsText = item.getAttribute("floor");

                try {
                    if (!floorsText.isEmpty()) {
                        int floors = Integer.parseInt(floorsText);
                        BuildingRecord record = new BuildingRecord(city, address, floors);
                        records.add(record);
                    } else {
                        System.out.println("Ошибка в строке " + (i+1) + ": пустое значение этажа");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка в строке " + (i+1) + ": не число '" + floorsText + "'");
                }
            }

        } catch (Exception e) {
            System.out.println("Ошибка при чтении XML: " + e.getMessage());
            e.printStackTrace();
        }
        return records;
    }
}