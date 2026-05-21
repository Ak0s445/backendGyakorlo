package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
 
    public static List<Rent> readContent() {
        try {
            return tryReadContent();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
            return null;
    }

    private static List<Rent> tryReadContent() throws FileNotFoundException {
        File file = new File("chef_berlesek_2024.csv");
        Scanner scanner = new Scanner(file);
        List<Rent> rents = new ArrayList<>();

        if (scanner.hasNextLine()) {
            scanner.nextLine(); // skip header
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] values = line.split(",");
            Rent rent = new Rent();
            rent.setUid(Integer.parseInt(values[0].trim()));
            rent.setChefid(Integer.parseInt(values[1].trim()));
            rent.setStartdate(LocalDate.parse(values[2].trim()));
            rent.setEnddate(LocalDate.parse(values[3].trim()));
            rent.setDaily_rate(Double.parseDouble(values[4].trim()));
            rent.setName(values[5].trim());
            rent.setCuisine(values[6].trim());
            rents.add(rent);
        }

        scanner.close();
        return rents;
    }
}
