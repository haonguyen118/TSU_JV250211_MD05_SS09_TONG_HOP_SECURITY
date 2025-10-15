package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.com.model.dto.BookRoomDto.RoomDto;
import ra.com.model.entity.Room;
import ra.com.repositories.IRoomRepository;
import ra.com.services.IRoomService;

@Service
@RequiredArgsConstructor
public class RoomService implements IRoomService {

    private final IRoomRepository roomRepository;

    @Override
    public Room addRoom(RoomDto roomDto) {
        Room room = roomRepository.findByRoomName(roomDto.getRoomName());
        if (room != null) {
            return null;
        } else {
            room = new Room();
            room.setRoomName(roomDto.getRoomName());
            room.setPrice(roomDto.getPrice());
            room.setType(roomDto.getType());
            room.setReservations(null);
            room.setEmpty(false);
            roomRepository.save(room);
            return room;
        }
    }

    @Override
    public Room updateRoom(Room room, Long id) {
        Room roomUpdate = roomRepository.findById(id).orElse(null);
        if (roomUpdate != null) {
            roomUpdate.setRoomName(room.getRoomName());
            roomUpdate.setPrice(room.getPrice());
            roomUpdate.setType(room.getType());
            roomUpdate.setReservations(null);
            roomUpdate.setEmpty(room.isEmpty());
            roomRepository.save(roomUpdate);
            return roomUpdate;
        }
        return null;
    }

    @Override
    public void deleteRoom(Long id) {
        try{
            roomRepository.deleteById(id);
        }catch (Exception ex){
            ex.printStackTrace();
        }

    }

    @Override
    public Room findById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }

    @Override
    public Room getRoomsByReservationId(Long reservationId) {
        return roomRepository.findById(reservationId).orElse(null);
    }

    @Override
    public Page<Room> getAllRooms(Pageable pageable) {
        return roomRepository.findAll(pageable);
    }
}
