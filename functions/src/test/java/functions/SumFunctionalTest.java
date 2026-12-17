package functions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SumFunctionalTest {

    @Test
    public void testLinearFunction() {
        Functional<LinearFunction> functional = new SumFunctional<>();
        LinearFunction f = new LinearFunction(2, 1, 0, 4);
        assertEquals(15, functional.getValue(f), 0.0001);
    }

    @Test
    public void testSinFunction() {
        Functional<SinFunction> functional = new SumFunctional<>();
        SinFunction f = new SinFunction(1, 1, 0, Math.PI);
        assertEquals(1, functional.getValue(f), 0.0001);
    }
}
