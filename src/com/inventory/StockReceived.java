package com.inventory;

public record StockReceived(
        String productId,
        int quantity
) {
}
