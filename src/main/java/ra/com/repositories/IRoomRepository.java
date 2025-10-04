package ra.com.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.entity.Room;

import java.util.List;

public interface IRoomRepository extends JpaRepository<Room, Long> {

    Room findByRoomName(String roomName);

//    Room getRoomsByReservationId(Long reservationId);
}
