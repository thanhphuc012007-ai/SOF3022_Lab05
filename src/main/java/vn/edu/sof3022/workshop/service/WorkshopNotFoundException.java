package vn.edu.sof3022.workshop.service;

public class WorkshopNotFoundException extends RuntimeException {

    public WorkshopNotFoundException(long id) {
        super("Không tìm thấy workshop có mã " + id + ".");
    }
}
