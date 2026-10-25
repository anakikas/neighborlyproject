package fall26.neighborly.domain;

import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface AnnouncementRepository extends CrudRepository<Announcement, Long> {
     List<Announcement> findByAnnouncementTypeId(Long id);
}

