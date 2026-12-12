package vn.edu.sof3022.workshop.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.model.Registration;
import vn.edu.sof3022.workshop.model.Workshop;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.EnumMap;
import java.util.Map;

@Service
public class NotificationDispatcher {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss dd/MM/yyyy");

    private final Map<NotificationType, NotificationService> services = new EnumMap<>(NotificationType.class);

    public NotificationDispatcher(
            @Qualifier("emailNotificationService") NotificationService emailNotificationService,
            @Qualifier("smsNotificationService") NotificationService smsNotificationService,
            @Qualifier("webNotificationService") NotificationService webNotificationService) {
        register(emailNotificationService);
        register(smsNotificationService);
        register(webNotificationService);
    }

    private void register(NotificationService notificationService) {
        services.put(notificationService.getType(), notificationService);
    }

    public String send(NotificationType type, Registration registration, Workshop workshop) {
        return serviceFor(type).send(registration, workshop);
    }

    public String preview(NotificationType type, Workshop workshop) {
        Registration sample = new Registration(9999, workshop.getId(), workshop.getTitle(),
                "Nguyễn Văn Mẫu", "SV00001", "sinhvien@example.com", "0901234567",
                type, LocalDateTime.now().format(FORMATTER));
        return serviceFor(type).buildContent(sample, workshop);
    }

    private NotificationService serviceFor(NotificationType type) {
        NotificationService notificationService = services.get(type);
        if (notificationService == null) {
            throw new IllegalArgumentException("Chưa có bean xử lý thông báo cho kiểu " + type);
        }
        return notificationService;
    }
}
