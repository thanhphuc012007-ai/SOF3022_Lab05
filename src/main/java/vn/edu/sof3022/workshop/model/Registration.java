package vn.edu.sof3022.workshop.model;

public class Registration {

    private final long id;
    private final long workshopId;
    private final String workshopTitle;
    private final String studentName;
    private final String studentCode;
    private final String email;
    private final String phone;
    private final NotificationType notificationType;
    private final String registeredAt;

    public Registration(long id, long workshopId, String workshopTitle, String studentName,
                        String studentCode, String email, String phone,
                        NotificationType notificationType, String registeredAt) {
        this.id = id;
        this.workshopId = workshopId;
        this.workshopTitle = workshopTitle;
        this.studentName = studentName;
        this.studentCode = studentCode;
        this.email = email;
        this.phone = phone;
        this.notificationType = notificationType;
        this.registeredAt = registeredAt;
    }

    public long getId() {
        return id;
    }

    public long getWorkshopId() {
        return workshopId;
    }

    public String getWorkshopTitle() {
        return workshopTitle;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public NotificationType getNotificationType() {
        return notificationType;
    }

    public String getNotificationLabel() {
        return notificationType.getLabel();
    }

    public String getRegisteredAt() {
        return registeredAt;
    }
}
