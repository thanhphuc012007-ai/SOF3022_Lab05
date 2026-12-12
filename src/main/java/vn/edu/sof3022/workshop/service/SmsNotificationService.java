package vn.edu.sof3022.workshop.service;

import org.springframework.stereotype.Service;
import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.model.Registration;
import vn.edu.sof3022.workshop.model.Workshop;

@Service("smsNotificationService")
public class SmsNotificationService implements NotificationService {

    @Override
    public NotificationType getType() {
        return NotificationType.SMS;
    }

    @Override
    public String buildContent(Registration registration, Workshop workshop) {
        String phone = registration.getPhone() == null || registration.getPhone().isBlank()
                ? "chưa cung cấp"
                : registration.getPhone();

        return """
                [SMS] Gửi tới số: %s
                Nội dung: Chào %s, đăng ký workshop "%s" thành công. Thời gian: %s, phòng %s. Mã đăng ký: #%d.
                """
                .formatted(phone, registration.getStudentName(), workshop.getTitle(),
                        workshop.getStartTime(), workshop.getRoom(), registration.getId())
                .strip();
    }
}
