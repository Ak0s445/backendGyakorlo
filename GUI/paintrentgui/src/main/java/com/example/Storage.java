package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
    public static List<Restoration> readContent() {
        try {
            return tryReadContent();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<Restoration> tryReadContent() throws FileNotFoundException {
        List<Restoration> restorationList = new ArrayList<>();
        File file = new File("restauralasok.csv");
        try(Scanner sc = new Scanner (file, "UTF-8")) {
            sc.nextLine();
            while(sc.hasNext()){
                String line = sc.nextLine();
                String[] lineArray = line.split(";");
                Restoration res = new Restoration();
                res.setId(Integer.parseInt(lineArray[0]));
                res.setPaintingid(Integer.parseInt(lineArray[1]));
                res.setDatum(LocalDate.parse(lineArray[2]));
                res.setMuvelet(lineArray[3]);
                res.setMegjegyzes(lineArray[4]);
                restorationList.add(res);
            }
        }

        return restorationList;
    }

    public void writeRestorations() {
        
    }
}

