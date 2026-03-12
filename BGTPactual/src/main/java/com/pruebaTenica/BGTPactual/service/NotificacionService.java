package com.pruebaTenica.BGTPactual.service;

import com.pruebaTenica.BGTPactual.models.User;

public interface NotificacionService {

    void sendNotification(User user, String message);
}
