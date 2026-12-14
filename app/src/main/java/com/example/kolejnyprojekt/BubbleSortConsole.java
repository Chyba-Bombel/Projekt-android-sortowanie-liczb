package com.example.kolejnyprojekt;

import java.util.Scanner;

public class BubbleSortConsole {
    private final int[] numbers = new int[10];

    public static void main(String[] args) {
        BubbleSortConsole application = new BubbleSortConsole();
        application.readNumbers();
        application.bubbleSort();
        application.displayNumbers();
    }

    private void readNumbers() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj 10 liczb calkowitych:");
        for (int i = 0; i < numbers.length; i++) {
            while (true) {
                System.out.print((i + 1) + ": ");
                if (scanner.hasNextInt()) {
                    numbers[i] = scanner.nextInt();
                    break;
                }
                scanner.next();
                System.out.println("To nie jest liczba calkowita. Sprobuj ponownie.");
            }
        }
        scanner.close();
    }

    private void bubbleSort() {
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - i - 1; j++) {
                if (numbers[j] < numbers[j + 1]) {
                    int temporary = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temporary;
                }
            }
        }
    }

    private void displayNumbers() {
        System.out.println("Posortowane malejaco:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
