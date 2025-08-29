package com.vengat.algsandjava.system.cache;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CustomIndex {

    private Map<LocalDate, Integer> indexMap = new ConcurrentHashMap<>();

    private List<DatePricePair> datePricePairs = new ArrayList<>();

    private static class DatePricePair {
        private LocalDate date;
        private double price;
        private int prevIndex;
        private int nextIndex;

        public DatePricePair(LocalDate date, double price, int prevIndex, int nextIndex) {
            this.date = date;
            this.price = price;
            this.prevIndex = prevIndex;
            this.nextIndex = nextIndex;
        }

        public LocalDate getDate() {
            return date;
        }

        public double getPrice() {
            return price;
        }

        public int getIndex() {
            return prevIndex;
        }

        public int getNextIndex() {
            return nextIndex;
        }
    }

    public void add(LocalDate date, double price) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        if (datePricePairs.isEmpty()) {
            datePricePairs.add(new DatePricePair(date, price, -1, -1));
            indexMap.put(date, 0);
            return;
        } else {
            DatePricePair lastPair = datePricePairs.get(datePricePairs.size() - 1);
            lastPair.nextIndex = datePricePairs.size();
        }
        datePricePairs.add(new DatePricePair(date, price, datePricePairs.size() - 1, -1));
        indexMap.put(date, datePricePairs.size() - 1);
    }

    public double getPrice(LocalDate date) {
        Integer index = indexMap.get(date);
        if (index == null) {
            throw new IllegalArgumentException("Date not found");
        }
        return datePricePairs.get(index).getPrice();
    }

    public List<DatePricePair> getRange(LocalDate startDate, LocalDate endDate) {
        List<DatePricePair> result = new ArrayList<>();
        Collections.sort(datePricePairs, Comparator.comparing(DatePricePair::getDate));

        int startIndex = binarySearch(startDate);
        int endIndex = binarySearch(endDate);

        for (int i = startIndex; i <= endIndex; i++) {
            result.add(datePricePairs.get(i));
        }

        return result;
    }

    private int binarySearch(LocalDate date) {
        int low = 0;
        int high = datePricePairs.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            LocalDate midDate = datePricePairs.get(mid).getDate();

            if (midDate.isEqual(date)) {
                return mid;
            } else if (midDate.isBefore(date)) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1; // Date not found
    }

}
