/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.calculadora;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


/**
 *
 * @author anton
 */
public class CalculadoraTest {
    
    public CalculadoraTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }
    
    @Test
    public void testSuma() {
        Calculadora calc = new Calculadora();
        assertEquals(5, calc.suma(2, 3));
    }

    @Test
    public void testResta() {
        Calculadora calc = new Calculadora();
        assertEquals(1, calc.resta(4, 3));
    }

    @Test
    public void testMultiplicacio() {
        Calculadora calc = new Calculadora();
        assertEquals(20, calc.multiplicacio(4, 5));
    }

    @Test
public void testDivisioPerZero() {
    Calculadora calc = new Calculadora();

    assertThrows(IllegalArgumentException.class, () -> {
        calc.divisio(10, 0);
    });
}

@Test
public void testDivisio() {
    Calculadora calc = new Calculadora();
    assertEquals(5, calc.divisio(10, 2));
}

@Test
public void testSumaNegatius() {
    Calculadora calc = new Calculadora();
    assertEquals(-5, calc.suma(-2, -3));
}
    
}
