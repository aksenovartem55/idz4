package functions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IntegralFunctionalTest {

    @Test
    public void testLinearFunction() {
        Functional<LinearFunction> functional = new IntegralFunctional<>(0, 3);
        LinearFunction f = new LinearFunction(2, 1, 0, 5);
        assertEquals(12, functional.getValue(f), 0.0001);
    }

    @Test
    public void testSinFunction() {
        Functional<SinFunction> functional = new IntegralFunctional<>(0, Math.PI);
        SinFunction f = new SinFunction(1, 1, 0, Math.PI);
        assertEquals(2, functional.getValue(f), 0.0001);
    }

    @Test
    public void testUpperOutsideDomainThrowsException() {
        Functional<LinearFunction> functional = new IntegralFunctional<>(0, 6);
        LinearFunction f = new LinearFunction(2, 1, 0, 5);
        assertThrows(IllegalArgumentException.class, () -> functional.getValue(f));
    }

    @Test
    public void testLowerOutsideDomainThrowsException() {
        Functional<LinearFunction> functional = new IntegralFunctional<>(-1, 3);
        LinearFunction f = new LinearFunction(2, 1, 0, 5);
        assertThrows(IllegalArgumentException.class, () -> functional.getValue(f));
    }

    @Test
    public void testLowerGreaterThanUpperThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new IntegralFunctional<LinearFunction>(3, 1));
    }
}
