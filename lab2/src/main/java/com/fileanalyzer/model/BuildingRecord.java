package com.fileanalyzer.model;

public class BuildingRecord {

    private String city;
    private String address;
    private int floors;

    // конструктор
    public BuildingRecord(String city, String address, int floors) {
        this.city = city;
        this.address = address;
        this.floors = floors;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public int getFloors() {
        return floors;
    }

    //вывод информации о записи
    @Override
    public String toString() {
        return "BuildingRecord{" +
                "city='" + city + '\'' +
                ", address='" + address + '\'' +
                ", floors=" + floors +
                '}';
    }

    //сравнения двух записей
    @Override
    public boolean equals(Object o) {
        // тот же самый объект в памяти
        if (this == o) return true;

        // не null ли и тот же ли класс
        if (o == null || getClass() != o.getClass()) return false;

        // Преобразуем Object в BuildingRecord
        BuildingRecord that = (BuildingRecord) o;

        // сравниваем все три поля
        return floors == that.floors &&
                city.equals(that.city) &&
                address.equals(that.address);
    }

    // 6. Метод для вычисления хеш-кода
    @Override
    public int hashCode() {
        return java.util.Objects.hash(city, address, floors);
    }
}