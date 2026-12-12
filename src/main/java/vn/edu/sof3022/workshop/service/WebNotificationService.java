package vn.edu.sof3022.workshop.service;

import org.springframework.stereotype.Service;
import vn.edu.sof3022.workshop.config.OrganizerInfo;
import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.model.Registration;
import vn.edu.sof3022.workshop.model.Workshop;

@Service("webNotificationService")
public class WebNotificationService implements NotificationService {

    private final OrganizerInfo organizerInfo;

    public WebNotificationService(OrganizerInfo organizerInfo) {
        this.organizerInfo = organizerInfo;
    }

    @Override
    public NotificationType getType() {
        return NotificationType.WEBSITE;
    }

    @Override
    public String buildContent(Registration registration, Workshop workshop) {
        return """
                [WEBSITE NOTIFICATION] Hiển thị trên thanh thông báo của website
                %s ơi, bạn đã đăng ký thành công workshop "%s"!
                Thời gian: %s | Phòng: %s
                Mã đăng ký: #%d | Liên hệ: %s - %s
                """
                .formatted(registration.getStudentName(), workshop.getTitle(), workshop.getStartTime(),
                        workshop.getRoom(), registration.getId(), organizerInfo.name(), organizerInfo.email())
                .strip();
    }
}
