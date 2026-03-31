package com.example;

public class Calculator {

  public static void main(String[] args) {

    Calculator c = new Calculator();
    int result = c.sum(new int[]{1, 2, 3, 4, 5});

  }

    // Berechnet die Summe einer Liste von Zahlen
    public int sum(int[] numbers) {
      int total = 0;
      for (int number : numbers) {
        if (number < 0) {
          continue; // negative Zahlen ignorieren
        }
        total += number;
      }
      return total;
    }

    // Bestimmt, ob eine Zahl gerade oder ungerade ist
    public String checkEvenOdd(int number) {
      if (number % 2 == 0) {
        return "Even";
      } else {
        return "Odd";
      }
    }

    // Berechnet die Fakultät einer Zahl
    public int factorial(int n) {
      if (n < 0) {
        throw new IllegalArgumentException("Negative numbers are not allowed.");
      } else if (n == 0) {
        return 1;
      } else {
        int result = 1;
        for (int i = 1; i <= n; i++) {
          result *= i;
        }
        return result;
      }
    }
  }