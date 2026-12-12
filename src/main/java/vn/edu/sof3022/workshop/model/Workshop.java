package vn.edu.sof3022.workshop.model;

public class Workshop {

    private final long id;
    private final String title;
    private final String description;
    private final String speaker;
    private final String room;
    private final String startTime;
    private final String category;
    private final int capacity;
    private int registeredCount;

    public Workshop(long id, String title, String description, String speaker, String room,
                    String startTime, String category, int capacity, int registeredCount) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.speaker = speaker;
        this.room = room;
        this.startTime = startTime;
        this.category = category;
        this.capacity = capacity;
        this.registeredCount = registeredCount;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getSpeaker() {
        return speaker;
    }

    public String getRoom() {
        return room;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getCategory() {
        return category;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRegisteredCount() {
        return registeredCount;
    }

    public int getRemainingSeats() {
        return Math.max(capacity - registeredCount, 0);
    }

    public boolean isFull() {
        return registeredCount >= capacity;
    }

    public void increaseRegisteredCount() {
        if (registeredCount < capacity) {
            registeredCount++;
        }
    }
}
