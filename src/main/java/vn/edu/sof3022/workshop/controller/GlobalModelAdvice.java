package vn.edu.sof3022.workshop.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import vn.edu.sof3022.workshop.config.OrganizerInfo;
import vn.edu.sof3022.workshop.config.RegistrationPolicy;
import vn.edu.sof3022.workshop.config.SemesterInfo;
import vn.edu.sof3022.workshop.config.SuccessMessage;
import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.service.NotificationSettings;

@ControllerAdvice
public class GlobalModelAdvice {

    private final SemesterInfo semesterInfo;
    private final OrganizerInfo organizerInfo;
    private final RegistrationPolicy registrationPolicy;
    private final SuccessMessage successMessage;
    private final NotificationSettings notificationSettings;

    public GlobalModelAdvice(SemesterInfo semesterInfo,
                             OrganizerInfo organizerInfo,
                             RegistrationPolicy registrationPolicy,
                             SuccessMessage successMessage,
                             NotificationSettings notificationSettings) {
        this.semesterInfo = semesterInfo;
        this.organizerInfo = organizerInfo;
        this.registrationPolicy = registrationPolicy;
        this.successMessage = successMessage;
        this.notificationSettings = notificationSettings;
    }

    @ModelAttribute("semester")
    public SemesterInfo semester() {
        return semesterInfo;
    }

    @ModelAttribute("organizer")
    public OrganizerInfo organizer() {
        return organizerInfo;
    }

    @ModelAttribute("policy")
    public RegistrationPolicy policy() {
        return registrationPolicy;
    }

    @ModelAttribute("defaultSuccessMessage")
    public SuccessMessage defaultSuccessMessage() {
        return successMessage;
    }

    @ModelAttribute("notificationTypes")
    public NotificationType[] notificationTypes() {
        return NotificationType.values();
    }

    @ModelAttribute("currentNotificationType")
    public NotificationType currentNotificationType() {
        return notificationSettings.getCurrentType();
    }
}
