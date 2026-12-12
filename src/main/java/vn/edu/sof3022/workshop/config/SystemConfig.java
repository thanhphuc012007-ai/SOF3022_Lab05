package vn.edu.sof3022.workshop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SystemConfig {

    @Bean
    public SemesterInfo semesterInfo() {
        return new SemesterInfo("Học kỳ 4 - Năm học 2025-2027", "05/09/2025", "20/12/2027");
    }

    @Bean
    public RegistrationPolicy registrationPolicy() {
        return new RegistrationPolicy(40);
    }

    @Bean
    public SuccessMessage successMessage() {
        return new SuccessMessage("Chúc mừng %s! Bạn đã đăng ký thành công workshop \"%s\".");
    }

    @Bean
    public OrganizerInfo organizerInfo() {
        return new OrganizerInfo("Trung tâm Đổi mới Sáng tạo",
                "workshop@xyz.edu.vn", "1900 1234");
    }
}
