package com.pruebaTenica.BGTPactual.notification;

import com.pruebaTenica.BGTPactual.models.User;
import org.springframework.stereotype.Service;

@Service
public class SmsNotificationService implements NotificationService {


    @Override
    public void send(User user, String message) {

        System.out.println("Enviando SMS a " + user.getPhone());
        System.out.println("Mensaje: " + message);
    }
}
