package com.velika12.year2023;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Day10 {

    private static List<List<Cell>> sketch = new ArrayList<>();

    public static void main(String[] args) throws FileNotFoundException {
        Integer startI = null, startJ = null;

        try (Scanner scanner = new Scanner(new File("input\\year2023\\input_day10.txt"))) {
            int j = 0;

            while (scanner.hasNextLine()) {
                String str = scanner.nextLine();

                List<Cell> line = new ArrayList<>();

                for (int i = 0; i < str.length(); i++) {
                    char symbol = str.charAt(i);

                    if (symbol == 'S') {
                        startI = i;
                        startJ = j;
                    }

                    line.add(new Cell(symbol));
                }

                sketch.add(line);
                j++;
            }
        }

        System.out.println(startI + ", " + startJ);

        Integer totalLength = measureLoop(startI, startJ);
        System.out.println("Total length: " + totalLength);
        System.out.println("Steps to the farthest point from start: " + totalLength / 2);

        System.out.println("Inner tiles count: " + countInnerTiles());

        sketch.forEach(line -> {
            line.forEach(System.out::print);
            System.out.println();
        });
    }

    private static Integer measureLoop(int i, int j) {
        Direction from = null;
        int length = 0;

        // start of everything
        // check all directions

        int maxI = sketch.get(j).size() - 1;
        int maxJ = sketch.size() - 1;

        Cell top = j == 0 ? null : sketch.get(j - 1).get(i);
        Cell right = i == maxI ? null : sketch.get(j).get(i + 1);
        Cell bottom = j == maxJ ? null : sketch.get(j + 1).get(i);
        Cell left = i == 0 ? null : sketch.get(j).get(i - 1);

        Direction startDirection1 = null;
        Direction startDirection2 = null;

        if (top != null && (top.direction1 == Direction.BOTTOM || top.direction2 == Direction.BOTTOM)) {
            j--;
            from = Direction.BOTTOM;
            startDirection1 = Direction.TOP;
        } else if (right != null && (right.direction1 == Direction.LEFT || right.direction2 == Direction.LEFT)) {
            i++;
            from = Direction.LEFT;
            startDirection1 = Direction.RIGHT;
        } else if (bottom != null && (bottom.direction1 == Direction.TOP || bottom.direction2 == Direction.TOP)) {
            j++;
            from = Direction.TOP;
            startDirection1 = Direction.BOTTOM;
        } else if (left != null && (left.direction1 == Direction.RIGHT || left.direction2 == Direction.RIGHT)) {
            i--;
            from = Direction.RIGHT;
            startDirection1 = Direction.LEFT;
        }

        length++;

        Cell current = sketch.get(j).get(i);
        current.partOfLoop = true;

        while (current.symbol != 'S') {
            // middle point
            Direction to = current.direction1 != from ? current.direction1 : current.direction2;
            if (to == Direction.TOP) {
                j--;
                from = Direction.BOTTOM;
            }
            if (to == Direction.RIGHT) {
                i++;
                from = Direction.LEFT;
            }
            if (to == Direction.BOTTOM) {
                j++;
                from = Direction.TOP;
            }
            if (to == Direction.LEFT) {
                i--;
                from = Direction.RIGHT;
            }

            length++;

            current = sketch.get(j).get(i);
            current.partOfLoop = true;
        }

        startDirection2 = from;

        // settings for start point
        current.direction1 = startDirection1;
        current.direction2 = startDirection2;

        if (Set.of(Direction.TOP, Direction.BOTTOM).contains(startDirection1) || Set.of(Direction.TOP, Direction.BOTTOM).contains(startDirection2)) {
            current.vertical = true;
        }
        if (Set.of(Direction.LEFT, Direction.RIGHT).contains(startDirection1) || Set.of(Direction.LEFT, Direction.RIGHT).contains(startDirection2)) {
            current.horizontal = true;
        }
        if (current.vertical && current.horizontal) {
            current.corner = true;
        }

        return length;
    }

    private static int countInnerTiles() {
        int innerCount = 0;
        for (int j = 0; j < sketch.size(); j++) {
            boolean inner = false;
            Cell lastCorner = null;

            int rightEdgeIndex = detectLoopRightEdgeIndex(j, sketch.get(j).size() - 1);

            // check line
            for (int i = 0; i < rightEdgeIndex; i++) {
                Cell current = sketch.get(j).get(i);
                if (current.partOfLoop) {
                    if (current.corner) {
                        if (lastCorner == null) {
                            lastCorner = current;
                        } else {
                            if (toSet(lastCorner.direction1, lastCorner.direction2, current.direction1, current.direction2).containsAll(Set.of(Direction.TOP, Direction.BOTTOM))) {
                                inner = !inner;
                            }
                            lastCorner = null;
                        }
                    } else {
                        if (current.vertical) {
                            inner = !inner;
                        }
                    }
                } else if (inner) {
                    current.innerCandidate = true;
                    System.out.println("i = " + i +  ", j = " + j + ", c = " + current.symbol);
                }
            }
        }

        System.out.println("---------");

        // check columns and count
        for (int i = 0; i < sketch.get(0).size(); i++) {
            boolean inner = false;
            Cell lastCorner = null;

            int bottomEdgeIndex = detectLoopBottomEdgeIndex(i, sketch.size() - 1);

            for (int j = 0; j < bottomEdgeIndex; j++) {
                Cell current = sketch.get(j).get(i);
                if (current.partOfLoop) {
                    if (current.corner) {
                        if (lastCorner == null) {
                            lastCorner = current;
                        } else {
                            if (toSet(lastCorner.direction1, lastCorner.direction2, current.direction1, current.direction2).containsAll(Set.of(Direction.RIGHT, Direction.LEFT))) {
                                inner = !inner;
                            }
                            lastCorner = null;
                        }
                    } else {
                        if (current.horizontal) {
                            inner = !inner;
                        }
                    }
                } else if (inner && current.innerCandidate) {
                    innerCount++;
                    System.out.println("i = " + i +  ", j = " + j + ", c = " + current.symbol);
                } else if (!inner && current.innerCandidate) {
                    current.innerCandidate = false;
                }
            }
        }

        return innerCount;
    }

    private static int detectLoopRightEdgeIndex(int j, int lastI) {
        int i = lastI;
        Cell current = sketch.get(j).get(i);

        while (!current.partOfLoop) {
            if (i == 0) {
                return -1;
            }
            current = sketch.get(j).get(--i);
        }

        return i;
    }

    private static int detectLoopBottomEdgeIndex(int i, int lastJ) {
        int j = lastJ;
        Cell current = sketch.get(j).get(i);

        while (!current.partOfLoop) {
            if (j == 0) {
                return -1;
            }
            current = sketch.get(--j).get(i);
        }

        return j;
    }

    private static Set<Direction> toSet(Direction... directions) {
        return new HashSet<>(Arrays.asList(directions));
    }
}

class Cell {
    char symbol;
    Direction direction1, direction2;
    boolean partOfLoop;
    boolean vertical;
    boolean horizontal;
    boolean corner;
    boolean innerCandidate;

    public Cell(char symbol) {
        switch (symbol) {
            case '|':
                this.symbol = '║';
                direction1 = Direction.TOP;
                direction2 = Direction.BOTTOM;
                vertical = true;
                break;
            case 'F':
                this.symbol = '╔';
                direction1 = Direction.BOTTOM;
                direction2 = Direction.RIGHT;
                vertical = true;
                horizontal = true;
                corner = true;
                break;
            case '-':
                this.symbol = '═';
                direction1 = Direction.LEFT;
                direction2 = Direction.RIGHT;
                horizontal = true;
                break;
            case '7':
                this.symbol = '╗';
                direction1 = Direction.LEFT;
                direction2 = Direction.BOTTOM;
                vertical = true;
                horizontal = true;
                corner = true;
                break;
            case 'J':
                this.symbol = '╝';
                direction1 = Direction.TOP;
                direction2 = Direction.LEFT;
                vertical = true;
                horizontal = true;
                corner = true;
                break;
            case 'L':
                this.symbol = '╚';
                direction1 = Direction.RIGHT;
                direction2 = Direction.TOP;
                vertical = true;
                horizontal = true;
                corner = true;
                break;
            default:
                this.symbol = symbol;
        }
    }

    @Override
    public String toString() {
        return partOfLoop ? String.valueOf(symbol) :
                innerCandidate ? "\u001B[42m" + "I" + "\u001B[0m" :
                        "\u001B[43m" + "O" + "\u001B[0m";
    }
}

enum Direction {
    TOP, RIGHT, BOTTOM, LEFT
}

/*
........
.F----7.
.|....|.
.L--7.|.
....|.|.
....LSJ.
*/