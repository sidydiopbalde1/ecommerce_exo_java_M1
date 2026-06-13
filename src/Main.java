

import com.catalog.CatalogModule;
import com.inventory.CatalogPort;
import com.inventory.InventoryFacade;
import com.inventory.NotificationPort;
import com.notifications.NotificationModule;
public class Main {

    public static void main(String[] args) {

        CatalogPort catalog =
                CatalogModule.create();

        NotificationPort notification =
                NotificationModule.create();

       InventoryFacade inventory =
        new InventoryFacade(
                catalog,
                notification
        );

inventory.receiveStock("P0012", 20);
    }
}
