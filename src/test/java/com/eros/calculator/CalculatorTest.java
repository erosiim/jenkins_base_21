package com.eros.calculator;

import org.junit.Test;

import static org.junit.Assert.*;

public class CalculatorTest {

    @Test
    public void add() {
        Calculator calculator = new Calculator();
        assertEquals(8, calculator.add(3, 5));
    }

    @Test
    public void substract() {
        Calculator calculator = new Calculator();
        assertEquals(10, calculator.substract(20,10));
    }
}