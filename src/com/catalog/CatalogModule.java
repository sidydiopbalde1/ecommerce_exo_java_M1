package com.catalog;

import com.inventory.CatalogPort;

public class CatalogModule {

    public static CatalogPort create() {
        return new CatalogService();
    }
}
