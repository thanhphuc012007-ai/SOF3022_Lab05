package vn.edu.sof3022.workshop.repository;

import vn.edu.sof3022.workshop.model.Workshop;

import java.util.List;
import java.util.Optional;

public interface WorkshopRepository {

    List<Workshop> findAll();

    Optional<Workshop> findById(long id);

    Workshop save(Workshop workshop);
}
