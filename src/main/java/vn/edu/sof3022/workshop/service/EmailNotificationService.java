package vn.edu.sof3022.workshop.service;

import org.springframework.stereotype.Service;
import vn.edu.sof3022.workshop.config.OrganizerInfo;
import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.model.Registration;
import vn.edu.sof3022.workshop.model.Workshop;

@Service("emailNotificationService")
public class EmailNotificationService implements NotificationService {

    private final OrganizerInfo organizerInfo;

    public EmailNotificationService(OrganizerInfo organizerInfo) {
        this.organizerInfo = organizerInfo;
    }

    @Override
    public NotificationType getType() {
        return NotificationType.EMAIL;
    }

    @Override
    public String buildContent(Registration registration, Workshop workshop) {
        return """
                [EMAIL] Gửi tới: %s
                Tiêu đề: Xác nhận đăng ký workshop "%s"
                Nội dung: Xin chào %s (%s), bạn đã đăng ký thành công workshop "%s".
                Thời gian: %s | Địa điểm: %s | Diễn giả: %s
                Đơn vị tổ chức: %s (%s)
                """
                .formatted(registration.getEmail(), workshop.getTitle(), registration.getStudentName(),
                        registration.getStudentCode(), workshop.getTitle(), workshop.getStartTime(),
                        workshop.getRoom(), workshop.getSpeaker(), organizerInfo.name(),
                        organizerInfo.hotline())
                .strip();
    }
}
