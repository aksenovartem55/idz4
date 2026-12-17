package goods;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ComparatorDemoTest {

    @Test
    public void testSortProducts() {
        Product apple = new Product("Яблоко", "Красное");
        Product banana = new Product("Банан", "Жёлтый");
        Product pear = new Product("Груша", "Зелёная");
        Product[] goods = {apple, banana, pear};

        ComparatorDemo.sortGoods(goods, new ProductComparator());

        assertArrayEquals(new Product[]{banana, pear, apple}, goods);
    }

    @Test
    public void testSortPieceProducts() {
        PieceProduct snickers = new PieceProduct("Сникерс", "Батончик", 0.05);
        PieceProduct mars = new PieceProduct("Марс", "Батончик", 0.05);
        PieceProduct twix = new PieceProduct("Твикс", "Печенье", 0.04);
        PieceProduct[] goods = {twix, snickers, mars};

        ComparatorDemo.sortGoods(goods, new ProductComparator());

        assertArrayEquals(new PieceProduct[]{mars, snickers, twix}, goods);
    }

    @Test
    public void testSortEmptyArray() {
        Product[] goods = {};

        ComparatorDemo.sortGoods(goods, new ProductComparator());

        assertEquals(0, goods.length);
    }
}
