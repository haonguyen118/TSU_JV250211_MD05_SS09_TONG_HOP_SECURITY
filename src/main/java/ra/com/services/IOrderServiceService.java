package ra.com.services;

import ra.com.model.dto.orderService.OrderServiceDto;
import ra.com.model.entity.OrderService;

import java.util.List;

public interface IOrderServiceService {

    OrderService addOrderService(OrderServiceDto orderServiceDto );

    OrderService updateOrderService(OrderServiceDto orderServiceDto, Long id);

    List<OrderService> getOrderServicesByReservationId(Long reservationId);


}
