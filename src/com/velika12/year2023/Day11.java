package com.velika12.year2023;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day11 {

    private static List<List<Character>> universe = new ArrayList<>();
    private static List<Galaxy> galaxies = new ArrayList<>();

    public static void main(String[] args) throws FileNotFoundException {

        try (Scanner scanner = new Scanner(new File("input\\year2023\\input_day11.txt"))) {

            while (scanner.hasNextLine()) {
                String str = scanner.nextLine();

                List<Character> line = new ArrayList<>();

                for (int i = 0; i < str.length(); i++) {
                    line.add(str.charAt(i));
                }

                universe.add(line);
            }
        }

        int maxJ = universe.size() - 1;
        int maxI = universe.get(0).size() - 1;

        for (int j = 0; j <= maxJ; j++) {
            for (int i = 0; i <= maxI; i++) {
                char c = universe.get(j).get(i);
                if (c == '#') {
                    galaxies.add(new Galaxy(i, j));
                }
            }
        }

        System.out.println(galaxies);

        //expandTheUniverse(1);
        expandTheUniverse(1000000 - 1);

        long total = 0;

        for (int i = 0; i < galaxies.size() - 1; i++) {
            Galaxy g1 = galaxies.get(i);

            for (int j = i + 1; j < galaxies.size(); j++) {
                Galaxy g2 = galaxies.get(j);
                total += calculateDistance(g1, g2);
            }
        }

        System.out.println("Total of all distances: " + total);
    }

    private static long calculateDistance(Galaxy g1, Galaxy g2) {
        return Math.abs(g1.expandedJ - g2.expandedJ) + Math.abs(g1.expandedI - g2.expandedI);
    }

    private static void expandTheUniverse(int step) {
        for (int j = 0; j < universe.size(); j++) {
            List<Character> line = universe.get(j);

            if (line.stream().anyMatch(c -> !c.equals('.'))) {
                continue;
            }

            for (Galaxy galaxy : galaxies) {
                if (galaxy.j > j) {
                    galaxy.expandedJ += step;
                }
            }
        }

        outer:
        for (int i = 0; i < universe.get(0).size(); i++) {
            for (int j = 0; j < universe.size(); j++) {
                char c = universe.get(j).get(i);
                if (c != '.') {
                    continue outer;
                }
            }

            for (Galaxy galaxy : galaxies) {
                if (galaxy.i > i) {
                    galaxy.expandedI += step;
                }
            }
        }
    }
}

class Galaxy {
    static int idCounter = 0;

    int id;
    int i;
    int j;
    int expandedI;
    int expandedJ;

    public Galaxy(int i, int j) {
        this.id = ++idCounter;
        this.i = expandedI = i;
        this.j = expandedJ = j;
    }

    @Override
    public String toString() {
        return "Galaxy{" +
                "id=" + id +
                ", i=" + i +
                ", j=" + j +
                '}';
    }
}