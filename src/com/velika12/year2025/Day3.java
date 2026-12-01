package com.velika12.year2025;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Day3 {

    public static void main(String[] args) throws FileNotFoundException {

        try (Scanner scanner = new Scanner(new File("input\\year2025\\input_day3.txt"))) {

            int batteriesNum = 2;
            int sum = 0;

            while (scanner.hasNextLine()) {
                String str = scanner.nextLine();
                char[] chars = str.toCharArray();
                char[] maxChars = initArray(batteriesNum);

                for (int i = 0; i < chars.length; i++) {
                    char c = chars[i];
                    for (int j = 0; j < maxChars.length; j++) {
                        if ()
                    }
                    // 01234 i < 5-(
                    // 01
//                    if (i < chars.length-(batteriesNum-1) && c > maxChars[0]) {
//                        maxChars[0] = c;
//                        maxChars[1] = '#';
//                    } else if (c > maxChars[1]) {
//                        maxChars[1] = c;
//                    }
                }
                System.out.println(str);
                System.out.println(maxChars);

                sum += Integer.parseInt(String.valueOf(maxChars));
            }

            System.out.println("Sum: " + sum);
        }

    }

    private static char[] initArray(int size) {
        char[] arr = new char[size];
        Arrays.fill(arr, '#');
        return arr;
    }

    private static void setMaxChar(char[] maxChars, int idx, char c) {
        maxChars[idx] = c;
        for (int i = idx+1; i < maxChars.length; i++) {
            maxChars[i] = '#';
        }
    }
}
