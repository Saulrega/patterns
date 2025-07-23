package patterns.testing.arrangeactassert;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    @Test
    public void testAdd() {
        // Arrange
        Calculator calc = new Calculator();

        // Act
        int result = calc.add(2, 3);

        // Assert
        assertEquals(5, result);
    }

    @Test
    public void testAddNegativeNumbers() {
        // Arrange
        Calculator calc = new Calculator();

        // Act
        int result = calc.add(-2, -4);

        // Assert
        assertEquals(-6, result);
    }
}
