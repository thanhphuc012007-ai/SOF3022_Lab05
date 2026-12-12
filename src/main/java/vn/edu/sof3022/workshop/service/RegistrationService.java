package vn.edu.sof3022.workshop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.edu.sof3022.workshop.config.RegistrationPolicy;
import vn.edu.sof3022.workshop.config.SuccessMessage;
import vn.edu.sof3022.workshop.dto.RegistrationForm;
import vn.edu.sof3022.workshop.dto.RegistrationResult;
import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.model.Registration;
import vn.edu.sof3022.workshop.model.Workshop;
import vn.edu.sof3022.workshop.repository.RegistrationRepository;
import vn.edu.sof3022.workshop.repository.WorkshopRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class RegistrationService {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss dd/MM/yyyy");

    private final WorkshopRepository workshopRepository;
    private final RegistrationRepository registrationRepository;
    private final RegistrationPolicy registrationPolicy;
    private final SuccessMessage successMessage;
    private final NotificationSettings notificationSettings;
    private final NotificationDispatcher notificationDispatcher;

    @Autowired
    public RegistrationService(WorkshopRepository workshopRepository,
                               RegistrationRepository registrationRepository,
                               RegistrationPolicy registrationPolicy,
                               SuccessMessage successMessage,
                               NotificationSettings notificationSettings,
                               NotificationDispatcher notificationDispatcher) {
        this.workshopRepository = workshopRepository;
        this.registrationRepository = registrationRepository;
        this.registrationPolicy = registrationPolicy;
        this.successMessage = successMessage;
        this.notificationSettings = notificationSettings;
        this.notificationDispatcher = notificationDispatcher;
    }

    public synchronized RegistrationResult register(long workshopId, RegistrationForm form) {
        NotificationType notificationType = notificationSettings.getCurrentType();
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new WorkshopNotFoundException(workshopId));

        if (workshop.isFull()) {
            return RegistrationResult.failure(
                    "Đăng ký thất bại: workshop \"" + workshop.getTitle() + "\" đã đủ số lượng chỗ ngồi.",
                    notificationType);
        }

        if (workshop.getRegisteredCount() >= registrationPolicy.maxRegistrationsPerWorkshop()) {
            return RegistrationResult.failure(
                    "Đăng ký thất bại: workshop đã đạt giới hạn "
                            + registrationPolicy.maxRegistrationsPerWorkshop()
                            + " đăng ký theo cấu hình của hệ thống.",
                    notificationType);
        }

        if (registrationRepository.existsByWorkshopIdAndStudentCode(workshopId, form.getStudentCode())) {
            return RegistrationResult.failure(
                    "Đăng ký thất bại: mã sinh viên " + form.getStudentCode()
                            + " đã đăng ký workshop này trước đó.",
                    notificationType);
        }

        workshop.increaseRegisteredCount();
        workshopRepository.save(workshop);

        String registeredAt = LocalDateTime.now().format(FORMATTER);
        Registration registration = new Registration(
                registrationRepository.nextId(),
                workshop.getId(),
                workshop.getTitle(),
                form.getStudentName(),
                form.getStudentCode(),
                form.getEmail(),
                form.getPhone(),
                notificationType,
                registeredAt);
        registrationRepository.save(registration);

        String notificationContent = notificationDispatcher.send(notificationType, registration, workshop);
        String message = successMessage.render(form.getStudentName(), workshop.getTitle());

        return RegistrationResult.success(message, registration, notificationType, notificationContent);
    }

    public List<Registration> findAll() {
        return registrationRepository.findAll();
    }
}
