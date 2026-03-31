package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    public void testSum() {
      assertEquals(6, calculator.sum(new int[]{1, 2, 3}));
      assertEquals(7, calculator.sum(new int[]{1, 2, 4}));
      assertEquals(63, calculator.sum(new int[]{11, 21, 31}));
    }

    @Test
    public void testCheckEvenOdd() {
      assertEquals("Even", calculator.checkEvenOdd(2));
      assertEquals("Odd", calculator.checkEvenOdd(3));
      assertEquals("Even", calculator.checkEvenOdd(0));
    }

    @Test
    public void testFactorial() {
      assertEquals(120, calculator.factorial(5));
      assertEquals(1, calculator.factorial(0));
      assertThrows(IllegalArgumentException.class, () -> {
        calculator.factorial(-1);
      });
    }
}