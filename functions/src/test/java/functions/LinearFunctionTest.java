package functions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LinearFunctionTest {

    @Test
    public void testValue() {
        LinearFunction f = new LinearFunction(2, 1, 0, 10);
        assertEquals(7, f.getValue(3), 0.0001);
    }

    @Test
    public void testArgumentOutsideThrowsException() {
        LinearFunction f = new LinearFunction(2, 1, 0, 10);
        assertThrows(IllegalArgumentException.class, () -> f.getValue(11));
        assertThrows(IllegalArgumentException.class, () -> f.getValue(-1));
    }

    @Test
    public void testLeftGreaterThanRightThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new LinearFunction(2, 1, 5, 0));
    }
}
