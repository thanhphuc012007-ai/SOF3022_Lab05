package vn.edu.sof3022.workshop.model;

public enum NotificationType {

    EMAIL("Email", "Gửi thông báo qua hộp thư điện tử của sinh viên"),
    SMS("SMS", "Gửi tin nhắn ngắn mô phỏng tới số điện thoại của sinh viên"),
    WEBSITE("Website notification", "Hiển thị thông báo ngay trên website");

    private final String label;
    private final String description;

    NotificationType(String label, String description) {
        this.label = label;
        this.description = description;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }
}
