package vn.edu.sof3022.workshop.config;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class BeanIdentity {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss dd/MM/yyyy");

    private final String scopeName;
    private final String id;
    private final String createdAt;
    private int viewCount;

    public BeanIdentity(String scopeName) {
        this.scopeName = scopeName;
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now().format(FORMATTER);
        this.viewCount = 0;
    }

    public String getShortId() {
        return id.substring(0, 8).toUpperCase();
    }

    public String getFullId() {
        return id;
    }

    public String getScopeName() {
        return scopeName;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public int getViewCount() {
        return viewCount;
    }

    public void increaseViewCount() {
        viewCount++;
    }
}
