package vn.edu.sof3022.workshop.service;

import org.springframework.stereotype.Service;
import vn.edu.sof3022.workshop.model.Workshop;
import vn.edu.sof3022.workshop.repository.WorkshopRepository;

import java.util.List;

@Service
public class WorkshopService {

    private final WorkshopRepository workshopRepository;

    public WorkshopService(WorkshopRepository workshopRepository) {
        this.workshopRepository = workshopRepository;
    }

    public List<Workshop> findAll() {
        return workshopRepository.findAll();
    }

    public Workshop getById(long id) {
        return workshopRepository.findById(id)
                .orElseThrow(() -> new WorkshopNotFoundException(id));
    }

    public int totalSeats() {
        return findAll().stream().mapToInt(Workshop::getCapacity).sum();
    }

    public int totalRegisteredSeats() {
        return findAll().stream().mapToInt(Workshop::getRegisteredCount).sum();
    }
}
