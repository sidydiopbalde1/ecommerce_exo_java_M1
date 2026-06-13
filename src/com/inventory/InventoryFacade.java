package com.inventory;

public class InventoryFacade {

    private final InventoryService service;

    public InventoryFacade(
            CatalogPort catalog,
            NotificationPort notification) {

        InventoryRepository repo = new InventoryRepository();

        Product p = new Product("P001", 0);
        repo.save(p);

        service = new InventoryService(
                repo,
                catalog,
                notification
        );
    }

    public void receiveStock(String productId,
                             int quantity) {
        service.receiveStock(productId, quantity);
    }
}
