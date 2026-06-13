package com.notifications;

import com.inventory.NotificationPort;
import com.inventory.StockReceived;

class SmsNotificationService
        implements NotificationPort {

    @Override
    public void notifyStockReceived(
            StockReceived stock
    ) {

        try {

            System.out.println(
                    "SMS : Stock reçu pour "
                            + stock.productId()
            );

        } catch (Exception e) {

            System.out.println(
                    "Erreur SMS ignorée."
            );
        }
    }
}
