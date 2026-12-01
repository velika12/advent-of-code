package com.velika12.year2023;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Day9 {

    public static void main(String[] args) throws FileNotFoundException {

        try (Scanner scanner = new Scanner(new File("input\\year2023\\input_day9.txt"))) {

            int sumOfExtrapolatedNextValues = 0;
            int sumOfExtrapolatedPreviousValues = 0;

            while (scanner.hasNextLine()) {
                String str = scanner.nextLine();
                List<Integer> values = Arrays.stream(str.split(" ")).map(Integer::parseInt).toList();
                sumOfExtrapolatedNextValues += extrapolateNextValue(values);
                sumOfExtrapolatedPreviousValues += extrapolatePreviousValue(values);
            }

            System.out.println("Sum of extrapolated next values: " + sumOfExtrapolatedNextValues);
            System.out.println("Sum of extrapolated previous values: " + sumOfExtrapolatedPreviousValues);
        }
    }

    private static Integer extrapolateNextValue(List<Integer> values) {
        if (values.stream().allMatch(v -> v.equals(0))) {
            return 0;
        }

        List<Integer> diffs = new ArrayList<>();
        for (int i = 1; i < values.size(); i++) {
            diffs.add(values.get(i) - values.get(i-1));
        }

        return values.get(values.size() - 1) + extrapolateNextValue(diffs);
    }

    private static Integer extrapolatePreviousValue(List<Integer> values) {
        if (values.stream().allMatch(v -> v.equals(0))) {
            return 0;
        }

        List<Integer> diffs = new ArrayList<>();
        for (int i = 1; i < values.size(); i++) {
            diffs.add(values.get(i) - values.get(i-1));
        }

        return values.get(0) - extrapolatePreviousValue(diffs);
    }
}