package com.inventory;

import java.util.HashMap;
import java.util.Map;

class InventoryRepository {

    private final Map<String, Product> products =
            new HashMap<>();

    Product findById(String id) {
        return products.get(id);
    }

    void save(Product product) {
        products.put(
                product.getId(),
                product
        );
    }
}
