package com.keyin.warehouse_api.algorithm;

import com.keyin.warehouse_api.model.Product;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InsertionSortTest {
    private final InsertionSort sort = new InsertionSort();

    @Test
    void sortsProductsByPriceAndPreservesEqualPriceOrder() {
        Product expensive = product(20, 1);
        Product firstCheap = product(5, 9);
        Product secondCheap = product(5, 4);
        List<Product> products = new ArrayList<>(List.of(expensive, firstCheap, secondCheap));

        assertEquals(List.of(firstCheap, secondCheap, expensive), sort.sortByPrice(products));
    }

    @Test
    void sortsProductsByStockAndPreservesEqualStockOrder() {
        Product plentiful = product(5, 10);
        Product firstLow = product(20, 2);
        Product secondLow = product(10, 2);
        List<Product> products = new ArrayList<>(List.of(plentiful, firstLow, secondLow));

        assertEquals(List.of(firstLow, secondLow, plentiful), sort.sortByStock(products));
    }

    @Test
    void handlesEmptyAndSingleProductLists() {
        Product product = product(5, 2);

        assertEquals(List.of(), sort.sortByPrice(new ArrayList<>()));
        assertEquals(List.of(), sort.sortByStock(new ArrayList<>()));
        assertEquals(List.of(product), sort.sortByPrice(new ArrayList<>(List.of(product))));
        assertEquals(List.of(product), sort.sortByStock(new ArrayList<>(List.of(product))));
    }

    private static Product product(double price, int stock) {
        Product product = new Product();
        product.setPrice(price);
        product.setStock(stock);
        return product;
    }
}
