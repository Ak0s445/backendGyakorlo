package com.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Solution {

    static List<Rent> rentList = Storage.readContent();

    // 2. Havi bevétel (HELYESEN – átfedéssel)
  public static void task02() {
    int month = Integer.parseInt(Input.input("Adjon meg egy hónapot (1-12): "));
    long sum = 0;

    for (Rent rent : rentList) {

        if (rent.getStartdate().getMonthValue() == month ||
            rent.getEnddate().getMonthValue() == month) {

            sum += rent.getTotalPrice();
        }
    }

    System.out.printf("A(z) %d. hónap bevétele: %,d euró\n", month, sum);
}

    // 3. Teljes éves bevétel
    public static void task03() {
        long sum = 0;

        for (Rent rent : rentList) {
            sum += rent.getTotalPrice();
        }

        System.out.printf("Teljes éves bevétel: %,d euró\n", sum);
    }

    // 4. Legdrágább bérlés
    public static void task04() {
        Rent max = rentList.get(0);

        for (Rent rent : rentList) {
            if (rent.getTotalPrice() > max.getTotalPrice()) {
                max = rent;
            }
        }

        System.out.printf("Legdrágább bérlés: %s (%d euró)\n",
                max.getName(), max.getTotalPrice());
    }

    // 5. Különböző séfek száma
    public static void task05() {
        Set<Integer> chefs = new HashSet<>();

        for (Rent rent : rentList) {
            chefs.add(rent.getChefid());
        }

        System.out.println("Különböző séfek száma: " + chefs.size());
    }

    // 6. Leggyakoribb séf
    public static void task06() {
        Map<String, Integer> stat = new HashMap<>();

        for (Rent rent : rentList) {
            String name = rent.getName();
            stat.put(name, stat.getOrDefault(name, 0) + 1);
        }

        String maxName = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : stat.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxName = entry.getKey();
            }
        }

        System.out.printf("Legtöbbször bérelt séf: %s (%d bérlés)\n",
                maxName, maxCount);
    }

    // 7. Konyhatípus statisztika
    public static void task07() {
        Map<String, Integer> stat = new HashMap<>();

        for (Rent rent : rentList) {
            String cuisine = rent.getCuisine();
            stat.put(cuisine, stat.getOrDefault(cuisine, 0) + 1);
        }

        System.out.println("Bérlések száma konyhatípusonként:");
        for (Map.Entry<String, Integer> entry : stat.entrySet()) {
            System.out.printf("%s: %d bérlés\n",
                    entry.getKey(), entry.getValue());
        }
    }

    // 8. Átlagos időtartam
    public static void task08() {
        long sumDays = 0;

        for (Rent rent : rentList) {
            long days = ChronoUnit.DAYS.between(
                    rent.getStartdate(),
                    rent.getEnddate()
            ) + 1;

            sumDays += days;
        }

        double avg = (double) sumDays / rentList.size();

        System.out.printf("Átlagos bérlési időtartam: %.2f nap\n", avg);
    }
}