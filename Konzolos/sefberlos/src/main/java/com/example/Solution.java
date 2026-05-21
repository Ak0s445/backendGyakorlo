package com.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Solution {

    private static List<Rent> rents;

    public static void task01() {
        rents = Storage.readContent();
        if (rents == null) {
            System.out.println("Nem sikerült beolvasni a fájlt.");
            return;
        }
        System.out.println("Beolvasott bérlések száma: " + rents.size());
    }

    public static void task02(int month) {
        if (rents == null || rents.isEmpty()) {
            System.out.println("Nincsenek bérlések.");
            return;
        }

        LocalDate monthStart = LocalDate.of(2024, month, 1);
        LocalDate monthEnd = monthStart.withDayOfMonth(monthStart.lengthOfMonth());
        double total = 0.0;

        for (Rent rent : rents) {
            LocalDate rentStart = rent.getStartdate();
            LocalDate rentEnd = rent.getEnddate();
            if (!rentEnd.isBefore(monthStart) && !rentStart.isAfter(monthEnd)) {
                total += rent.getTotalPrice();
            }
        }

        System.out.printf("Összbevétel %d. hónapban: %.2f\n", month, total);
    }

    public static void task03() {
        if (rents == null || rents.isEmpty()) {
            System.out.println("Nincsenek bérlések.");
            return;
        }

        double total = 0.0;
        for (Rent rent : rents) {
            total += rent.getTotalPrice();
        }
        System.out.printf("Teljes éves bevétel (2024): %.2f\n", total);
    }

    public static void task04() {
        if (rents == null || rents.isEmpty()) {
            System.out.println("Nincsenek bérlések.");
            return;
        }

        Rent mostExpensive = rents.get(0);
        for (Rent rent : rents) {
            if (rent.getTotalPrice() > mostExpensive.getTotalPrice()) {
                mostExpensive = rent;
            }
        }
        System.out.println("A legdrágább bérlés: " + mostExpensive + ", TotalPrice=" + mostExpensive.getTotalPrice());
    }

    public static void task05() {
        if (rents == null || rents.isEmpty()) {
            System.out.println("Nincsenek bérlések.");
            return;
        }

        Set<Integer> chefIds = new HashSet<>();
        for (Rent rent : rents) {
            chefIds.add(rent.getChefid());
        }
        System.out.println("Különböző bérelt séfek száma: " + chefIds.size());
    }

    public static void task06() {
        if (rents == null || rents.isEmpty()) {
            System.out.println("Nincsenek bérlések.");
            return;
        }

        Map<String, Integer> countByName = new HashMap<>();
        for (Rent rent : rents) {
            countByName.merge(rent.getName(), 1, Integer::sum);
        }

        String mostFrequent = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : countByName.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }
        System.out.println("Leggyakrabban bérelt séf: " + mostFrequent + " (" + maxCount + " alkalom)");
    }

    public static void task07() {
        if (rents == null || rents.isEmpty()) {
            System.out.println("Nincsenek bérlések.");
            return;
        }

        Map<String, Integer> cuisineCounts = new HashMap<>();
        for (Rent rent : rents) {
            cuisineCounts.merge(rent.getCuisine(), 1, Integer::sum);
        }

        System.out.println("Bérlések száma konyhatípusonként:");
        for (Map.Entry<String, Integer> e : cuisineCounts.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }
    }

    public static void task08() {
        if (rents == null || rents.isEmpty()) {
            System.out.println("Nincsenek bérlések.");
            return;
        }

        double totalDays = 0.0;
        int count = 0;
        for (Rent rent : rents) {
            long days = ChronoUnit.DAYS.between(rent.getStartdate(), rent.getEnddate()) + 1;
            totalDays += days;
            count++;
        }

        double avg = count == 0 ? 0.0 : totalDays / count;
        System.out.printf("Átlagos bérlési időtartam (nap): %.2f\n", avg);
    }
}
