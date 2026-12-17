package functions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExpFunctionTest {

    @Test
    public void testValue() {
        ExpFunction f = new ExpFunction(2, 1, -1, 1);
        assertEquals(2 * Math.E + 1, f.getValue(1), 0.0001);
    }

    @Test
    public void testArgumentOutsideThrowsException() {
        ExpFunction f = new ExpFunction(1, 0, 0, 1);
        assertThrows(IllegalArgumentException.class, () -> f.getValue(-0.5));
        assertThrows(IllegalArgumentException.class, () -> f.getValue(2));
    }

    @Test
    public void testLeftGreaterThanRightThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new ExpFunction(1, 0, 2, 1));
    }
}
