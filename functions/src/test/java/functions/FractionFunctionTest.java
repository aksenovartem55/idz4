package functions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FractionFunctionTest {

    @Test
    public void testValue() {
        FractionFunction f = new FractionFunction(1, 1, 1, -1, 2, 5);
        assertEquals(2, f.getValue(3), 0.0001);
    }

    @Test
    public void testConstantDenominator() {
        FractionFunction f = new FractionFunction(2, 1, 0, 4, 0, 10);
        assertEquals(1.75, f.getValue(3), 0.0001);
    }

    @Test
    public void testDenominatorZeroRightOfSegment() {
        FractionFunction f = new FractionFunction(1, 1, 1, -1, -5, 0);
        assertEquals(0.5, f.getValue(-3), 0.0001);
    }

    @Test
    public void testArgumentOutsideThrowsException() {
        FractionFunction f = new FractionFunction(1, 1, 1, -1, 2, 5);
        assertThrows(IllegalArgumentException.class, () -> f.getValue(6));
        assertThrows(IllegalArgumentException.class, () -> f.getValue(1.5));
    }

    @Test
    public void testLeftGreaterThanRightThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new FractionFunction(1, 1, 1, -1, 5, 2));
    }

    @Test
    public void testZeroDenominatorThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new FractionFunction(1, 1, 0, 0, 0, 1));
    }

    @Test
    public void testDenominatorZeroInsideSegmentThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new FractionFunction(1, 1, 1, -1, 0, 2));
    }
}
