package ra.com.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.com.model.dto.BookRoomDto.RoomDto;
import ra.com.model.entity.Room;

public interface IRoomService {
    Room addRoom (RoomDto roomDto);

    Room updateRoom (Room room, Long id);

    void deleteRoom (Long id);

    Page<Room> getAllRooms (Pageable pageable);

     Room findById(Long id);

     Room getRoomsByReservationId(Long reservationId);
}
