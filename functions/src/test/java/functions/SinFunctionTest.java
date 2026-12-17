package functions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SinFunctionTest {

    @Test
    public void testValue() {
        SinFunction f = new SinFunction(2, 3, 0, Math.PI);
        assertEquals(2, f.getValue(Math.PI / 6), 0.0001);
    }

    @Test
    public void testArgumentOutsideThrowsException() {
        SinFunction f = new SinFunction(1, 1, 0, 1);
        assertThrows(IllegalArgumentException.class, () -> f.getValue(2));
        assertThrows(IllegalArgumentException.class, () -> f.getValue(-1));
    }

    @Test
    public void testLeftGreaterThanRightThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new SinFunction(1, 1, 3, 1));
    }
}
