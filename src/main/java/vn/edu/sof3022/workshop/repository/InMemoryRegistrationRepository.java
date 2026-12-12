package vn.edu.sof3022.workshop.repository;

import org.springframework.stereotype.Repository;
import vn.edu.sof3022.workshop.model.Registration;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryRegistrationRepository implements RegistrationRepository {

    private final Map<Long, Registration> registrations = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1000);

    @Override
    public long nextId() {
        return idGenerator.incrementAndGet();
    }

    @Override
    public synchronized Registration save(Registration registration) {
        registrations.put(registration.getId(), registration);
        return registration;
    }

    @Override
    public synchronized List<Registration> findAll() {
        return new ArrayList<>(registrations.values());
    }

    @Override
    public synchronized Optional<Registration> findById(long id) {
        return Optional.ofNullable(registrations.get(id));
    }

    @Override
    public synchronized boolean existsByWorkshopIdAndStudentCode(long workshopId, String studentCode) {
        return registrations.values().stream()
                .anyMatch(registration -> registration.getWorkshopId() == workshopId
                        && registration.getStudentCode().equalsIgnoreCase(studentCode));
    }
}
