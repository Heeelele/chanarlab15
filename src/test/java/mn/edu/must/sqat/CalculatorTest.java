package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    void multiplyPositiveNumbers() {
        assertEquals(42, calc.multiply(6, 7));
    }

    @Test
    void multiplyByZero() {
        assertEquals(0, calc.multiply(Integer.MAX_VALUE, 0));
    }

    @Test
    void multiplyWithNegativeFactor() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    void divideEvenly() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    void divideZeroNumerator() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    void dividePositiveTruncatesTowardZero() {
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    void divideNegativeDivisorTruncatesTowardZero() {
        assertEquals(-3, calc.divide(7, -2));
    }

    @Test
    void divideNegativeTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    void divideAroundZero() {
        assertEquals(-7, calc.divide(7, -1));
        assertEquals(7, calc.divide(7, 1));
        assertEquals(7, calc.divide(-7, -1));
        assertEquals(-7, calc.divide(-7, 1));
    }

    @Test
    void divideByZeroThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> calc.divide(7, 0));
        assertEquals("0-д хуваах боломжгүй", error.getMessage());
    }

    @Test
    void percentOfFraction() {
        assertEquals(100.0 / 3, calc.percentOf(1, 3), 1e-10);
    }

    @Test
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(10, 0));
    }

    @Test
    void percentOfLargeNegativeValue() {
        assertEquals(-100.0, calc.percentOf(-Integer.MAX_VALUE, Integer.MAX_VALUE));
    }
}
