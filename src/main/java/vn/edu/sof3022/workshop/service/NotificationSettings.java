package vn.edu.sof3022.workshop.service;

import org.springframework.stereotype.Service;
import vn.edu.sof3022.workshop.model.NotificationType;

import java.util.concurrent.atomic.AtomicReference;

@Service
public class NotificationSettings {

    private final AtomicReference<NotificationType> currentType =
            new AtomicReference<>(NotificationType.EMAIL);

    public NotificationType getCurrentType() {
        return currentType.get();
    }

    public void setCurrentType(NotificationType notificationType) {
        currentType.set(notificationType);
    }
}
