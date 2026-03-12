package com.pruebaTenica.BGTPactual.notification;

import com.pruebaTenica.BGTPactual.models.User;

public interface NotificationService {

    void send(User user, String message);
}
