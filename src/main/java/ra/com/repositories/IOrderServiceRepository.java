package ra.com.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.dto.orderService.OrderServiceDto;
import ra.com.model.entity.OrderService;

import java.util.List;

public interface IOrderServiceRepository extends JpaRepository<OrderService,Long> {
    List<OrderService> findAllByReservation_Id(Long ReservationId);
}
