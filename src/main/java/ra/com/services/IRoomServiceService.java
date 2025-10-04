package ra.com.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.com.model.dto.roomService.RoomServiceDto;
import ra.com.model.entity.RoomsService;
import ra.com.services.ipm.RoomService;

public interface IRoomServiceService {

    RoomsService addService(RoomServiceDto serviceDto);

    RoomsService updateService(RoomServiceDto serviceDto, Long id);

    void deleteService(Long id);

    Page<RoomsService> findAllRooms(Pageable pageable);

    RoomsService findById(Long id);
}
