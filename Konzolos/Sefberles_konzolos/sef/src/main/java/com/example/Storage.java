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
            System.out.println(e.getMessage());
           
        }
        return null;
    }

    public static List<Rent> tryReadContent() throws FileNotFoundException {
        List<Rent> rentList = new ArrayList<>();
        File file = new File("chef_berlesek_2024.csv");
        try(Scanner sc = new Scanner(file, "UTF-8")) {
            sc.nextLine(); 
            while(sc.hasNext()) {
                String line = sc.nextLine(); 
                String lineArray[] = line.split(",");
                Rent rent = new Rent();
                rent.setUid(Integer.parseInt(lineArray[0]));
                rent.setChefid(Integer.parseInt(lineArray[1]));
                rent.setStartdate(LocalDate.parse(lineArray[2]));
                rent.setEnddate(LocalDate.parse(lineArray[3]));
                rent.setDaily_rate(Integer.parseInt(lineArray[4]));
                rent.setName(lineArray[5]);
                rent.setCuisine(lineArray[6]);
                rent.calcAndSetTotalPrice();
                rentList.add(rent);
            }

            
        };
        return rentList;
    }
}
