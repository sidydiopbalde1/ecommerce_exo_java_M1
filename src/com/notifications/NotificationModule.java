package com.notifications;


import com.inventory.NotificationPort;

public class NotificationModule {

    public static NotificationPort create() {
        return new SmsNotificationService();
    }
}
