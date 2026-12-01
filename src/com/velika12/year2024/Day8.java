package com.velika12.year2024;

import com.velika12.utils.Point;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Day8 {

    public static void main(String[] args) throws FileNotFoundException {

        Map<Character, List<Point>> antennaMap = new HashMap<>();
        Set<Point> antinodes = new HashSet<>();
        Integer maxX = null;
        Integer maxY = null;

        try (Scanner scanner = new Scanner(new File("input\\year2024\\input_day8.txt"))) {
            int line = 0;

            while (scanner.hasNextLine()) {
                String str = scanner.nextLine();

                if (maxX == null) maxX = str.length() - 1;

                for (int i = 0; i < str.length(); i++) {
                    char current = str.charAt(i);
                    if (current != '.') {
                        if (!antennaMap.containsKey(current)) {
                            antennaMap.put(current, new ArrayList<>());
                        }
                        antennaMap.get(current).add(new Point(i, line, current));
                    }
                }

                line++;
            }

            maxY = line - 1;

            antennaMap.forEach((key, value) -> System.out.println(key + " : " + value));
        }

        for (Character freq : antennaMap.keySet()) {
            List<Point> antennas = antennaMap.get(freq);
            for (int i = 0; i < antennas.size() - 1; i++) {
                for (int j = i + 1; j < antennas.size(); j++) {
                    Point antenna1 = antennas.get(i);
                    Point antenna2 = antennas.get(j);

                    int aX1 = 2*antenna1.x() - antenna2.x();
                    int aY1 = 2*antenna1.y() - antenna2.y();

                    if (aX1 >= 0 && aX1 <= maxX && aY1 >= 0 && aY1 <= maxY) {
                        antinodes.add(new Point(aX1, aY1, '#'));
                    }

                    int aX2 = 2*antenna2.x() - antenna1.x();
                    int aY2 = 2*antenna2.y() - antenna1.y();

                    if (aX2 >= 0 && aX2 <= maxX && aY2 >= 0 && aY2 <= maxY) {
                        antinodes.add(new Point(aX2, aY2, '#'));
                    }
                }
            }
        }

        System.out.println(antinodes);
        System.out.println("Unique antinodes: " + antinodes.size());
    }
}
