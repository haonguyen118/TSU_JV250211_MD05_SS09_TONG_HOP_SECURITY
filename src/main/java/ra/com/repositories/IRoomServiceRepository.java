package ra.com.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.entity.RoomsService;

import java.util.List;

public interface IRoomServiceRepository extends JpaRepository<RoomsService, Long> {
   RoomsService findByName(String name);

}
