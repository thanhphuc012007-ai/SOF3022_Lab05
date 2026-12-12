package vn.edu.sof3022.workshop.dto;

import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.model.Registration;

public record RegistrationResult(
        boolean success,
        String message,
        Registration registration,
        NotificationType notificationType,
        String notificationContent) {

    public static RegistrationResult success(String message, Registration registration,
                                             NotificationType notificationType,
                                             String notificationContent) {
        return new RegistrationResult(true, message, registration, notificationType, notificationContent);
    }

    public static RegistrationResult failure(String message, NotificationType notificationType) {
        return new RegistrationResult(false, message, null, notificationType, null);
    }
}
