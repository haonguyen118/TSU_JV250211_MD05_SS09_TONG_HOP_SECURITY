package ra.com.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.dto.orderService.OrderServiceDto;
import ra.com.model.entity.OrderService;

public interface IOrderServiceRepository extends JpaRepository<OrderService,Long> {
}
