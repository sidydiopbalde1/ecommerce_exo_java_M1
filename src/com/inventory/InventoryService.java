package com.inventory;


class InventoryService {

    private final InventoryRepository repository;
    private final CatalogPort catalogPort;
    private final NotificationPort notificationPort;

    InventoryService(
            InventoryRepository repository,
            CatalogPort catalogPort,
            NotificationPort notificationPort
    ) {
        this.repository = repository;
        this.catalogPort = catalogPort;
        this.notificationPort = notificationPort;
    }

    void receiveStock(
            String productId,
            int quantity
    ) {

        Product product =
                repository.findById(productId);

        if (product == null) {
            throw new IllegalArgumentException(
                    "Produit introuvable"
            );
        }

        product.receiveStock(quantity);

        repository.save(product);

        StockReceived event =
                new StockReceived(
                        productId,
                        quantity
                );

        catalogPort.productAvailable(event);

        notificationPort.notifyStockReceived(event);
    }
}
