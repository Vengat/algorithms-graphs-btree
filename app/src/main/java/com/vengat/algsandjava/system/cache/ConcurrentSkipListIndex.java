package com.vengat.algsandjava.system.cache;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

public class ConcurrentSkipListIndex {

    private static class DatePricePair {
        private LocalDate date;
        private double price;

        public DatePricePair(LocalDate date, double price) {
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

    private final NavigableMap<LocalDate, List<DatePricePair>> datePriceMap = new ConcurrentSkipListMap<>();

    public void add(DatePricePair pair) {
        datePriceMap.computeIfAbsent(pair.getDate(), k -> new ArrayList<>()).add(pair);
    }

    public void addList(LocalDate date, List<DatePricePair> pairs) {
        datePriceMap.computeIfAbsent(date, k -> new ArrayList<>()).addAll(pairs);
    }

    public NavigableMap<LocalDate, List<DatePricePair>> getRange(LocalDate startDate, LocalDate endDate) {
        endDate = endDate.plusDays(1);
        return datePriceMap.subMap(startDate, true, endDate, false);
    }

    public NavigableMap<LocalDate, List<DatePricePair>> getPricesBeforeDate(LocalDate endDate) {
        return datePriceMap.headMap(endDate, false);
    }

    public NavigableMap<LocalDate, List<DatePricePair>> getPricesAfterDate(LocalDate startDate) {
        return datePriceMap.tailMap(startDate, true);
    }

    public NavigableMap<LocalDate, List<DatePricePair>> getFullRange() {
        return datePriceMap;
    }

    public void clear() {
        datePriceMap.clear();
    }

    public int size() {
        return datePriceMap.size();
    }

    public boolean isEmpty() {
        return datePriceMap.isEmpty();
    }

    public boolean containsDate(LocalDate date) {
        return datePriceMap.containsKey(date);
    }

    public boolean containsExactPrice(double price) {
        return datePriceMap.values().stream().flatMap(List::stream).anyMatch(pair -> pair.getPrice() == price);
    }

    public boolean remove(LocalDate date) {
        return datePriceMap.remove(date) != null;
    }

    public boolean remove(DatePricePair pair) {
        return datePriceMap.getOrDefault(pair.getDate(), new ArrayList<>()).remove(pair);
    }

    public boolean remove(LocalDate date, double price) {
        return datePriceMap.getOrDefault(date, new ArrayList<>()).removeIf(pair -> pair.getPrice() == price);
    }

}
