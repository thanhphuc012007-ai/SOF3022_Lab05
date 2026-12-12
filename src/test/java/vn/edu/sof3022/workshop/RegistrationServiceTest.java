package vn.edu.sof3022.workshop;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import vn.edu.sof3022.workshop.dto.RegistrationForm;
import vn.edu.sof3022.workshop.dto.RegistrationResult;
import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.service.NotificationSettings;
import vn.edu.sof3022.workshop.service.RegistrationService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class RegistrationServiceTest {

    @Autowired
    private RegistrationService registrationService;

    @Autowired
    private NotificationSettings notificationSettings;

    @AfterEach
    void resetNotificationChannel() {
        notificationSettings.setCurrentType(NotificationType.EMAIL);
    }

    @Test
    void dangKyThanhCongVaTraVeNoiDungThongBaoTheoKenhDaChon() {
        notificationSettings.setCurrentType(NotificationType.EMAIL);
        RegistrationForm form = form("SV2026001", "Nguyễn Văn An", "an@example.com", "0901234567");

        RegistrationResult result = registrationService.register(3, form);

        assertTrue(result.success());
        assertNotNull(result.registration());
        assertEquals(NotificationType.EMAIL, result.notificationType());
        assertTrue(result.notificationContent().contains("[EMAIL]"));
        assertTrue(result.notificationContent().contains("Nguyễn Văn An"));
        assertTrue(result.message().contains("Chúc mừng"));
    }

    @Test
    void tuChoiKhiSinhVienDangKyTrungWorkshop() {
        RegistrationForm form = form("SVDUP001", "Trần Thị Bình", "binh@example.com", "0901234567");
        RegistrationResult first = registrationService.register(1, form);
        RegistrationResult second = registrationService.register(1, form);

        assertTrue(first.success());
        assertFalse(second.success());
        assertTrue(second.message().contains("đã đăng ký workshop này trước đó"));
    }

    @Test
    void tuChoiKhiWorkshopDaDuSoLuongChoNgoi() {
        RegistrationForm form = form("SVFULL01", "Lê Minh Cường", "cuong@example.com", "0901234567");

        RegistrationResult result = registrationService.register(2, form);

        assertFalse(result.success());
        assertTrue(result.message().contains("đã đủ số lượng chỗ ngồi"));
    }

    @Test
    void kenhSmsDuocSuDungKhiAdminThayDoiCauHinh() {
        notificationSettings.setCurrentType(NotificationType.SMS);
        RegistrationForm form = form("SVSMS001", "Phạm Quốc Dũng", "dung@example.com", "0912345678");

        RegistrationResult result = registrationService.register(4, form);

        assertTrue(result.success());
        assertEquals(NotificationType.SMS, result.notificationType());
        assertTrue(result.notificationContent().contains("[SMS]"));
        assertTrue(result.notificationContent().contains("0912345678"));
    }

    private RegistrationForm form(String studentCode, String name, String email, String phone) {
        RegistrationForm form = new RegistrationForm();
        form.setStudentCode(studentCode);
        form.setStudentName(name);
        form.setEmail(email);
        form.setPhone(phone);
        return form;
    }
}
