package finder;

import org.junit.jupiter.api.Test;
import quadratic.QuadraticTrinomial;

import static org.junit.jupiter.api.Assertions.*;

public class RootFinderTest {

    @Test
    public void testTwoRoots() {
        RootFinder finder = new RootFinder(new QuadraticTrinomial(1, -3, 2));
        assertEquals(2, finder.getLargestRoot(), 0.0001);
    }

    @Test
    public void testOneRoot() {
        RootFinder finder = new RootFinder(new QuadraticTrinomial(1, -2, 1));
        assertEquals(1, finder.getLargestRoot(), 0.0001);
    }

    @Test
    public void testNoRootsThrowsException() {
        RootFinder finder = new RootFinder(new QuadraticTrinomial(1, 0, 1));
        assertThrows(IllegalStateException.class, () -> finder.getLargestRoot());
    }
}
