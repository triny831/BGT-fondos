package com.pruebaTenica.BGTPactual.service;

import com.pruebaTenica.BGTPactual.models.User;
import org.springframework.stereotype.Service;

@Service
public class NotificactionServiceImpl implements NotificacionService {
    @Override
    public void sendNotification(User user, String message) {

        if ("EMAIL".equals(user.getNotificationPreference())) {
            System.out.println("Sending EMAIL to " + user.getEmail());
        }
    }
}
