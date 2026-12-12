package vn.edu.sof3022.workshop.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import vn.edu.sof3022.workshop.model.Workshop;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryWorkshopRepository implements WorkshopRepository {

    private final Map<Long, Workshop> workshops = new LinkedHashMap<>();

    @PostConstruct
    public void seedData() {
        save(new Workshop(1, "Spring Boot căn bản: Xây dựng REST API",
                "Làm quen với Spring Boot, Dependency Injection và xây dựng REST API đầu tiên.",
                "TS. Nguyễn Văn An", "Phòng A201", "08:00 - 11:00, 15/09/2026",
                "Lập trình", 40, 12));
        save(new Workshop(2, "Thiết kế UI/UX cho ứng dụng web",
                "Nguyên tắc thiết kế giao diện thân thiện, dễ dùng và tiếp cận người dùng.",
                "ThS. Trần Thị Bình", "Phòng B105", "13:00 - 16:00, 18/09/2026",
                "Thiết kế", 30, 30));
        save(new Workshop(3, "Kiểm thử tự động với JUnit 5",
                "Viết unit test, kiểm thử tầng service và controller trong dự án Java.",
                "ThS. Lê Minh Cường", "Phòng A303", "08:00 - 10:30, 22/09/2026",
                "Kiểm thử", 25, 5));
        save(new Workshop(4, "Làm việc nhóm hiệu quả với Git và GitHub",
                "Quản lý mã nguồn, phân nhánh, xử lý xung đột và quy trình pull request.",
                "Anh Phạm Quốc Dũng", "Hội trường C1", "14:00 - 17:00, 25/09/2026",
                "Kỹ năng mềm", 50, 20));
        save(new Workshop(5, "Trí tuệ nhân tạo trong phát triển phần mềm",
                "Ứng dụng AI hỗ trợ viết code, kiểm thử và review dự án thực tế.",
                "TS. Hoàng Thị Em", "Hội trường C2", "08:30 - 11:30, 28/09/2026",
                "Trí tuệ nhân tạo", 60, 45));
    }

    @Override
    public synchronized List<Workshop> findAll() {
        return new ArrayList<>(workshops.values());
    }

    @Override
    public synchronized Optional<Workshop> findById(long id) {
        return Optional.ofNullable(workshops.get(id));
    }

    @Override
    public synchronized Workshop save(Workshop workshop) {
        workshops.put(workshop.getId(), workshop);
        return workshop;
    }
}
