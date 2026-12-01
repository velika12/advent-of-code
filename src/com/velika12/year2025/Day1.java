package com.velika12.year2025;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Day1 {

    public static void main(String[] args) throws FileNotFoundException {

        try (Scanner scanner = new Scanner(new File("input\\year2025\\input_day1.txt"))) {

            int pointer = 50;
            int zerosCounter1 = 0;
            int zerosCounter2 = 0;
            boolean accurateZeroInPrevStep = false;

            while (scanner.hasNextLine()) {
                String str = scanner.nextLine();
                int delta = Integer.parseInt(str.substring(1));
                zerosCounter2 += delta / 100;
                delta = delta % 100;

                if (str.startsWith("L")) {
                    delta = -delta;
                }

                pointer += delta;
                System.out.println("debug: " + pointer);

                if (pointer > 100) {
                    pointer = pointer % 100;
                    zerosCounter2++;
                } else if (pointer < 0) {
                    pointer += 100;
                    if (!accurateZeroInPrevStep) {
                        zerosCounter2++;
                    }
                } else if (pointer == 100) {
                    pointer = 0;
                }

                System.out.println(pointer);

                if (pointer == 0) {
                    accurateZeroInPrevStep = true;
                    zerosCounter1++;
                } else {
                    accurateZeroInPrevStep = false;
                }
            }

            //1123
            System.out.println("Zeros counter 1: " + zerosCounter1);

            zerosCounter2 += zerosCounter1;
            System.out.println("Zeros counter 2: " + zerosCounter2);
        }
    }
}
