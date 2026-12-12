package vn.edu.sof3022.workshop.repository;

import vn.edu.sof3022.workshop.model.Registration;

import java.util.List;
import java.util.Optional;

public interface RegistrationRepository {

    long nextId();

    Registration save(Registration registration);

    List<Registration> findAll();

    Optional<Registration> findById(long id);

    boolean existsByWorkshopIdAndStudentCode(long workshopId, String studentCode);
}
