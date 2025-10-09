package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.com.model.dto.orderService.OrderServiceDto;
import ra.com.model.entity.OrderService;
import ra.com.model.entity.Reservation;
import ra.com.model.entity.RoomsService;
import ra.com.repositories.IOrderServiceRepository;
import ra.com.services.IOrderServiceService;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceService implements IOrderServiceService {

    private final ReservationService reservationService;

    private final RoomServiceService roomService;


    private final IOrderServiceRepository orderServiceRepository;


    @Override
    public OrderService addOrderService(OrderServiceDto orderServiceDto) {
        RoomsService roomsService = roomService.findById(orderServiceDto.getRoomServicesId());
        if (roomsService != null) {
            roomsService.setId(orderServiceDto.getRoomServicesId());
        }

        Reservation reservation = reservationService.findById(orderServiceDto.getReservationId());
        if (reservation != null) {
            reservation.setId(orderServiceDto.getReservationId());
        }

        OrderService orderService = new OrderService();
        orderService.setRoomService(roomsService);
        orderService.setReservation(reservation);
        orderService.setQuantity(orderServiceDto.getQuantity());
        orderService.setCreatedDate(LocalDateTime.now());
        orderServiceRepository.save(orderService);
        return orderService;
    }

    @Override
    public OrderService updateOrderService(OrderServiceDto orderServiceDto, Long id) {
        RoomsService roomsService = roomService.findById(orderServiceDto.getRoomServicesId());
        if (roomsService != null) {
            roomsService.setId(id);
        }
        Reservation reservation = reservationService.findById(orderServiceDto.getReservationId());
        if (reservation != null) {
            reservation.setId(id);
        }
        OrderService orderService = orderServiceRepository.findById(id).orElse(null);
        if (orderService != null) {
            orderService.setRoomService(roomsService);
            orderService.setReservation(reservation);
            orderService.setQuantity(orderServiceDto.getQuantity());
            orderService.setCreatedDate(LocalDateTime.now());
            orderServiceRepository.save(orderService);
            return orderService;
        }
        return null;
    }

    @Override
    public List<OrderService> getOrderServicesByReservationId(Long reservationId) {
        Reservation reservation = reservationService.findById(reservationId);
        if (reservation != null) {
            List<OrderService> orderServiceList = orderServiceRepository.findAll();
            return orderServiceList;
        }
        return null;
    }

    public OrderService getOrderServiceById(Long id) {
      return orderServiceRepository.findById(id).orElse(null);
    }

    public List<OrderService> getOrderServiceByReservatonId(Long reservatonId) {
        return orderServiceRepository.findAllByReservation_Id(reservatonId);
    }
}
