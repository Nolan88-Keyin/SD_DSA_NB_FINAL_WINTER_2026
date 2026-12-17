package com.keyin.warehouse_api.algorithm;

import com.keyin.warehouse_api.model.Product;
import java.util.List;

public class InsertionSort {

    public List<Product> sortByPrice(List<Product> products) {

        for (int i = 1; i < products.size(); i++) {

            Product current = products.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    products.get(j).getPrice() > current.getPrice()) {

                products.set(j + 1, products.get(j));
                j--;
            }

            products.set(j + 1, current);
        }

        return products;
    }

    public List<Product> sortByStock(List<Product> products) {

        for (int i = 1; i < products.size(); i++) {

            Product current = products.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    products.get(j).getStock() > current.getStock()) {

                products.set(j + 1, products.get(j));
                j--;
            }

            products.set(j + 1, current);
        }

        return products;
    }

}
