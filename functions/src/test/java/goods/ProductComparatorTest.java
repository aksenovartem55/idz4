package goods;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductComparatorTest {

    private ProductComparator comparator = new ProductComparator();

    @Test
    public void testByName() {
        Product p1 = new Product("Арбуз", "Большой");
        Product p2 = new Product("Банан", "Большой");
        assertTrue(comparator.compare(p1, p2) < 0);
        assertTrue(comparator.compare(p2, p1) > 0);
    }

    @Test
    public void testByDescriptionWhenNamesEqual() {
        Product p1 = new Product("Яблоко", "Зелёное");
        Product p2 = new Product("Яблоко", "Красное");
        assertTrue(comparator.compare(p1, p2) < 0);
        assertTrue(comparator.compare(p2, p1) > 0);
    }

    @Test
    public void testEqualProducts() {
        Product p1 = new Product("Яблоко", "Красное");
        Product p2 = new Product("Яблоко", "Красное");
        assertEquals(0, comparator.compare(p1, p2));
    }
}
