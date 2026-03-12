package com.pruebaTenica.BGTPactual.notification;

import com.pruebaTenica.BGTPactual.models.User;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationService {


    @Override
    public void send(User user, String message) {
        System.out.println("Enviando EMAIL a " + user.getEmail());
        System.out.println("Mensaje: " + message);
    }
}
