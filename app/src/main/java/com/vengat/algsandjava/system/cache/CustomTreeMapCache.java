package com.vengat.algsandjava.system.cache;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class CustomTreeMapCache {

    private static class DatePrice {
        private final LocalDate date;
        private final double price;

        public DatePrice(LocalDate date, double price) {
            this.date = date;
            this.price = price;
        }

        public LocalDate getDate() {
            return date;
        }

        public double getPrice() {
            return price;
        }
    }

    private final TreeMap<LocalDate, List<DatePrice>> datePriceMap = new TreeMap<>();

    public void add(DatePrice pair) {
        datePriceMap.computeIfAbsent(pair.getDate(), k -> new ArrayList<>()).add(pair);
    }

    public List<DatePrice> get(LocalDate date) {
        return datePriceMap.get(date);
    }

    public List<DatePrice> getRange(LocalDate startDate, LocalDate endDate) {
        List<DatePrice> result = new ArrayList<>();
        for (LocalDate date = startDate; date.isBefore(endDate); date = date.plusDays(1)) {
            List<DatePrice> datePrices = datePriceMap.get(date);
            if (datePrices != null) {
                result.addAll(datePrices);
            }
        }
        return result;
    }

}
