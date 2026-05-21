package com.example;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {

    public static List<Car> readCars() {
        List<Car> cars = new ArrayList<>();

        try {
            Scanner scanner = new Scanner(new File("cars.csv"), "UTF-8");
            scanner.nextLine(); // fejléc kihagyása

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] fields = line.split(",");

                Car car = new Car(
                        Integer.parseInt(fields[0]), // id
                        fields[1],                   // brand
                        fields[2],                   // model
                        fields[3],                   // licensePlate
                        Integer.parseInt(fields[4]), // year
                        Integer.parseInt(fields[5])  // dailyPrice
                );

                cars.add(car);
            }

            scanner.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cars;
    }

    public static List<Booking> readBookings() {
        List<Booking> bookings = new ArrayList<>();

        try {
            Scanner scanner = new Scanner(new File("bookings.csv"), "UTF-8");
            scanner.nextLine(); // fejléc kihagyása

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] fields = line.split(",");

                Booking booking = new Booking(
                        Integer.parseInt(fields[0]), // id
                        LocalDate.parse(fields[1]),  // startDate
                        LocalDate.parse(fields[2]),  // endDate
                        Integer.parseInt(fields[3]), // carId
                        Long.parseLong(fields[4]),   // totalPrice
                        fields[5]                   // userUID
                );

                bookings.add(booking);
            }

            scanner.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bookings;
    }
}