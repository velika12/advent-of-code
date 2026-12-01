package com.velika12.year2023;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Day8 {

    private static final Map<String, Node> allNodes = new HashMap<>();

    public static void main(String[] args) throws FileNotFoundException {

        char[] instructions;

        try (Scanner scanner = new Scanner(new File("input\\year2023\\input_day8.txt"))) {
            instructions = scanner.nextLine().toCharArray();

            scanner.nextLine();

            Pattern pattern = Pattern.compile("\\w{3}");

            while (scanner.hasNext()) {
                String line = scanner.nextLine();
                Matcher matcher = pattern.matcher(line);

                matcher.find();
                String currentName = matcher.group();

                matcher.find();
                String leftName = matcher.group();

                matcher.find();
                String rightName = matcher.group();

                Node leftNode = getOrCreate(leftName);
                Node rightNode = getOrCreate(rightName);
                Node currentNode = getOrCreate(currentName);

                currentNode.left = leftNode;
                currentNode.right = rightNode;
                allNodes.put(currentName, currentNode);
            }
        }

        System.out.println(allNodes);

        executePart1(instructions);
        System.out.println("------");
        executePart2(instructions);
    }

    private static void executePart2(char[] instructions) {
        List<Node> currentNodes = allNodes.entrySet().stream()
                .filter(e -> e.getKey().endsWith("A"))
                .map(Map.Entry::getValue)
                .toList();

        BigInteger totalSteps = currentNodes.stream()
                .map(node -> findNumberOfStepsToReachFirstZ(node, instructions))
                .map(Day8::getPrimeFactors)
                .flatMap(Collection::stream)
                .distinct()
                .map(BigInteger::valueOf)
                .reduce(BigInteger::multiply)
                .get();

        System.out.println("Total steps: " + totalSteps);
    }

    private static int findNumberOfStepsToReachFirstZ(Node node, char[] instructions) {
        System.out.println("Starting from " + node.name);

        int idx = 0;
        int steps = 0;

        while (!node.name.endsWith("Z")) {
            if (idx >= instructions.length) {
                idx = 0;
            }

            char direction = instructions[idx++];

            node = move(node, direction);

            steps++;
        }

        System.out.println("Steps to reach 1st Z: " + steps);

        return steps;
    }

    private static Set<Integer> getPrimeFactors(int number) {
        Set<Integer> primes = new HashSet<>();
        int div = 2;
        while (number > 1) {
            while (number % div == 0) {
                number = number / div;
                primes.add(div);
            }
            div++;
        }

        return primes;
    }

    private static Node move(Node current, char direction) {
        if (direction == 'L') {
            return current.left;
        } else {
            return current.right;
        }
    }


    private static void executePart1(char[] instructions) {
        Node current = allNodes.get("AAA");
        int idx = 0;
        int steps = 0;

        while (!current.name.equals("ZZZ")) {
            if (idx >= instructions.length) {
                idx = 0;
            }

            char direction = instructions[idx++];

            if (direction == 'L') {
                current = current.left;
            } else {
                current = current.right;
            }

            steps++;
        }

        System.out.println("Steps: " + steps);
    }

    private static Node getOrCreate(String name) {
        Node node = allNodes.get(name);
        if (node == null) {
            node = new Node(name);
            allNodes.put(name, node);
        }
        return node;
    }
}

class Node {
    String name;
    Node left;
    Node right;

    public Node(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Node{" +
                "name='" + name + '\'' +
                ", left=" + left.name +
                ", right=" + right.name +
                '}';
    }
}