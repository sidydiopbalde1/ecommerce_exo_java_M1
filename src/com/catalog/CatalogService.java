package com.catalog;

import com.inventory.CatalogPort;
import com.inventory.StockReceived;

class CatalogService
        implements CatalogPort {

    @Override
    public void productAvailable(
            StockReceived stock
    ) {

        System.out.println(
                "CATALOGUE : "
                        + stock.productId()
                        + " est maintenant disponible."
        );
    }
}
