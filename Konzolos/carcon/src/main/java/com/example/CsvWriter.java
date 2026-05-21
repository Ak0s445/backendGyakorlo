package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvWriter {

    public static void write(String fileName, List<String> lines) {
        try {
            FileWriter writer = new FileWriter(fileName);

            for (String line : lines) {
                writer.write(line);
                writer.write("\n");
            }

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}