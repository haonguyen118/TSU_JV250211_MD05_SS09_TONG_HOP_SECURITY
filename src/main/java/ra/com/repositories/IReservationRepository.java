package ra.com.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.entity.Reservation;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {


}
