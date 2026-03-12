package com.pruebaTenica.BGTPactual.notification;

import org.springframework.stereotype.Component;

@Component
public class NotificationFactory {

    private final EmailNotificationService emailNotificationService;
    private final SmsNotificationService smsNotificationService;

    public NotificationFactory(EmailNotificationService emailNotificationService, SmsNotificationService smsNotificationService) {
        this.emailNotificationService = emailNotificationService;
        this.smsNotificationService = smsNotificationService;
    }

    public NotificationService getService(String preference) {
        if ("SMS".equalsIgnoreCase(preference)) {
            return smsNotificationService;
        }

        return emailNotificationService;
    }
}
