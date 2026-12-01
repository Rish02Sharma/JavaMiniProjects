package org.example.testCase;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTestCases {

    private final Calculator calculator = new Calculator();

    @Test
    void testAdd(){
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }

    @Test
    void testMultiplication() {
        assertEquals(6, calculator.multiply(3, 2));
    }

}
