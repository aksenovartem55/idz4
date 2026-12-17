package quadratic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuadraticTrinomialTest {

    @Test
    public void testTwoRoots() {
        QuadraticTrinomial t = new QuadraticTrinomial(1, -3, 2);
        assertArrayEquals(new double[]{1, 2}, t.solve(), 0.0001);
    }

    @Test
    public void testOneRoot() {
        QuadraticTrinomial t = new QuadraticTrinomial(1, -2, 1);
        assertArrayEquals(new double[]{1}, t.solve(), 0.0001);
    }

    @Test
    public void testNoRoots() {
        QuadraticTrinomial t = new QuadraticTrinomial(1, 0, 1);
        assertEquals(0, t.solve().length);
    }

    @Test
    public void testNegativeA() {
        QuadraticTrinomial t = new QuadraticTrinomial(-1, 0, 1);
        assertArrayEquals(new double[]{-1, 1}, t.solve(), 0.0001);
    }

    @Test
    public void testZeroAThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new QuadraticTrinomial(0, 2, 1));
    }
}
