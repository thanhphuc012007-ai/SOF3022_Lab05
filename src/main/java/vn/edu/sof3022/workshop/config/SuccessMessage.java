package vn.edu.sof3022.workshop.config;

public record SuccessMessage(String template) {

    public String render(String studentName, String workshopTitle) {
        return template.formatted(studentName, workshopTitle);
    }
}
