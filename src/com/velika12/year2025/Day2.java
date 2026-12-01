package com.velika12.year2025;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day2 {

    public static void main(String[] args) throws FileNotFoundException {

        try (Scanner scanner = new Scanner(new File("input\\year2025\\input_day2.txt"))) {

            String str = "";
            while (scanner.hasNextLine()) {
                str = scanner.nextLine();
            }

            String[] rangeStrArr = str.split(",");
            long sum = 0;

            for (String rangeStr : rangeStrArr) {
                String startStr = rangeStr.split("-")[0];
                String endStr = rangeStr.split("-")[1];

                System.out.printf("Range: %s - %s%n", startStr, endStr);

                long start = Long.parseLong(startStr);
                long end = Long.parseLong(endStr);

                for (long i = start; i <= end; i++) {
                    String iStr = String.valueOf(i);
                    if (isInvalid(iStr)) {
                        System.out.println(iStr);
                        sum += i;
                    }
                }
            }

            System.out.println("Sum: " + sum);
        }
    }

    private static boolean isInvalid(String iStr) {
        List<Integer> possibleNumOfPartsList = calculateDividers(iStr.length());
        for (int numOfParts : possibleNumOfPartsList) {
            if (isInvalid(iStr, numOfParts)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isInvalid(String iStr, int numOfParts) {
        int step = iStr.length() / numOfParts;
        for (int iStart = 0; iStart < iStr.length() - step; iStart += step) {
            String partLeft = iStr.substring(iStart, iStart + step);
            String partRight = iStr.substring(iStart + step, iStart + 2*step);
            if (!partLeft.equals(partRight)) {
                return false;
            }
        }
        return true;
    }

    private static List<Integer> calculateDividers(int number) {
        List<Integer> dividers = new ArrayList<>();
        for (int i = 2; i < number + 1; i++) {
            if (number % i == 0) {
                dividers.add(i);
            }
        }
        return dividers;
    }
}
