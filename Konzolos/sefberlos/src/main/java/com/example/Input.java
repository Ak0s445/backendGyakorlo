package com.example;

import java.util.Scanner;

public class Input {

    public static int readMonth() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Adjon meg egy hónapot (1-12): ");
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                int month = Integer.parseInt(line);
                if (month >= 1 && month <= 12) {
                    return month;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.print("Érvénytelen hónap. Kérem, adjon meg egy számot 1 és 12 között: ");
        }
    }
}
