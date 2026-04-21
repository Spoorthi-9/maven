package com.bnmit;

import static org.junit.jupiter.api.Assertions.*;



import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
class CalculatorTest {
Calculator calculator = new Calculator();
@Test
void testAddition() {
  assertEquals(10, calculator.add(5,5));
}
@Test
void testDivision() {
  assertEquals(2, calculator.divide(10,5));
}
@Test
void testMultiply() {
  assertEquals(20, calculator.multiply(4, 5));
}
@Test
void testSubtract(){
    assertEquals(50, calculator.subtract(100,50));
}


}
