package vn.edu.sof3022.workshop.service;

import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.model.Registration;
import vn.edu.sof3022.workshop.model.Workshop;

public interface NotificationService {

    NotificationType getType();

    String buildContent(Registration registration, Workshop workshop);

    default String send(Registration registration, Workshop workshop) {
        return buildContent(registration, workshop);
    }
}
