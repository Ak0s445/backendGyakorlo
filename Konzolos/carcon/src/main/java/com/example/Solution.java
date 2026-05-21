package com.example;

import java.time.temporal.ChronoUnit;
import java.util.*;

public class Solution {

    static List<Car> cars = Storage.readCars();
    static List<Booking> bookings = Storage.readBookings();

    // 1) Autók napi díj szerint csökkenő sorrendben
    public static void task01() {
        cars.sort((c1, c2) -> c2.getDailyPrice() - c1.getDailyPrice());

        System.out.println("Autók napi díj szerint:");
        for (Car car : cars) {
            System.out.println(car);
        }
    }

    // 2) Foglalások autó márkával + bérleti díjjal
    public static void task02() {
        System.out.println("Foglalások:");

        for (Booking booking : bookings) {
            for (Car car : cars) {
                if (booking.getCarId() == car.getId()) {
                    System.out.println(car.getBrand() + " - " + booking.getTotalPrice() + " euró");
                }
            }
        }
    }

    // 3) Legtöbbször foglalt autó
    public static void task03() {
        Map<Integer, Integer> stat = new HashMap<>();

        for (Booking booking : bookings) {
            int carId = booking.getCarId();
            stat.put(carId, stat.getOrDefault(carId, 0) + 1);
        }

        int maxCarId = -1;
        int maxCount = 0;

        for (Map.Entry<Integer, Integer> entry : stat.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxCarId = entry.getKey();
            }
        }

        for (Car car : cars) {
            if (car.getId() == maxCarId) {
                System.out.println("Legtöbbször foglalt autó: " + car.getBrand());
            }
        }
    }

    // 4) Legtöbb bevételt hozó autó
    public static void task04() {
        Map<Integer, Long> stat = new HashMap<>();

        for (Booking booking : bookings) {
            int carId = booking.getCarId();
            stat.put(carId, stat.getOrDefault(carId, 0L) + booking.getTotalPrice());
        }

        int maxCarId = -1;
        long maxRevenue = 0;

        for (Map.Entry<Integer, Long> entry : stat.entrySet()) {
            if (entry.getValue() > maxRevenue) {
                maxRevenue = entry.getValue();
                maxCarId = entry.getKey();
            }
        }

        for (Car car : cars) {
            if (car.getId() == maxCarId) {
                System.out.println("Legtöbb bevételt hozó autó: " + car.getBrand());
            }
        }
    }

    // 5) Átlagos bérlési idő
    public static void task05() {
        long sumDays = 0;

        for (Booking booking : bookings) {
            long days = ChronoUnit.DAYS.between(
                    booking.getStartDate(),
                    booking.getEndDate()
            ) + 1;

            sumDays += days;
        }

        double avg = (double) sumDays / bookings.size();

        System.out.printf("Átlagos bérlési idő: %.2f nap\n", avg);
    }

    // 6) Legutóbbi foglalás
    public static void task06() {
        Booking latest = bookings.get(0);

        for (Booking booking : bookings) {
            if (booking.getStartDate().isAfter(latest.getStartDate())) {
                latest = booking;
            }
        }

        for (Car car : cars) {
            if (car.getId() == latest.getCarId()) {
                System.out.println("Legutóbbi foglalás: " + car.getBrand());
            }
        }
    }

    // 7) Teljes bevétel
    public static void task07() {
        long sum = 0;

        for (Booking booking : bookings) {
            sum += booking.getTotalPrice();
        }

        System.out.println("Teljes bevétel: " + sum + " euró");
    }

    public static void task08() {
    Map<String, Long> monthlyRevenue = new TreeMap<>();

    for (Booking b : bookings) {
        String month = b.getStartDate().getYear() + "-" +
                       String.format("%02d", b.getStartDate().getMonthValue());

        monthlyRevenue.put(month,
                monthlyRevenue.getOrDefault(month, 0L) + b.getTotalPrice());
    }

    List<String> lines = new ArrayList<>();
    lines.add("month,revenue");

    for (Map.Entry<String, Long> e : monthlyRevenue.entrySet()) {
        lines.add(e.getKey() + "," + e.getValue());
    }

    CsvWriter.write("foglalasok.csv", lines);
}

public static void task09() {
    Map<Integer, Long> revenueByCar = new HashMap<>();

    for (Booking b : bookings) {
        revenueByCar.put(
                b.getCarId(),
                revenueByCar.getOrDefault(b.getCarId(), 0L) + b.getTotalPrice()
        );
    }

    List<String> lines = new ArrayList<>();
    lines.add("brand,revenue");

    for (Car car : cars) {
        long revenue = revenueByCar.getOrDefault(car.getId(), 0L);
        lines.add(car.getBrand() + "," + revenue);
    }

    CsvWriter.write("bevetes.csv", lines);
}

public static void task10() {
    Set<Integer> usedCars = new HashSet<>();

    for (Booking b : bookings) {
        usedCars.add(b.getCarId());
    }

    List<String> lines = new ArrayList<>();
    lines.add("id,brand,model,plate,year,dailyPrice");

    for (Car car : cars) {
        if (!usedCars.contains(car.getId())) {
            lines.add(
                    car.getId() + "," +
                    car.getBrand() + "," +
                    car.getModel() + "," +
                    car.getLicensePlate() + "," +
                    car.getYear() + "," +
                    car.getDailyPrice()
            );
        }
    }

    CsvWriter.write("nemhasznalt.csv", lines);
}

public static void task11() {
    Map<String, Integer> sum = new HashMap<>();
    Map<String, Integer> count = new HashMap<>();

    for (Car car : cars) {
        sum.put(car.getBrand(),
                sum.getOrDefault(car.getBrand(), 0) + car.getDailyPrice());

        count.put(car.getBrand(),
                count.getOrDefault(car.getBrand(), 0) + 1);
    }

    List<String> lines = new ArrayList<>();
    lines.add("brand,averagePrice");

    for (String brand : sum.keySet()) {
        double avg = (double) sum.get(brand) / count.get(brand);
        lines.add(brand + "," + String.format("%.2f", avg));
    }

    CsvWriter.write("berkat.csv", lines);
}
}