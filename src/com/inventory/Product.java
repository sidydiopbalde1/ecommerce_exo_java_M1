package com.inventory;



class Product {

    private final String id;
    private int quantity;

    Product(String id, int quantity) {
        this.id = id;
        this.quantity = quantity;
    }

    void receiveStock(int qty) {

        if (qty <= 0) {
            throw new IllegalArgumentException(
                    "Quantité invalide"
            );
        }

        quantity += qty;
    }

    String getId() {
        return id;
    }

    int getQuantity() {
        return quantity;
    }
}
