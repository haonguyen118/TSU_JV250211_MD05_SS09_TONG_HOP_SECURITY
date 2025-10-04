package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.com.model.dto.roomService.RoomServiceDto;
import ra.com.model.entity.RoomsService;
import ra.com.repositories.IRoomServiceRepository;
import ra.com.services.IRoomServiceService;
@Service
@RequiredArgsConstructor
public class RoomServiceService implements IRoomServiceService {

    private final IRoomServiceRepository roomServiceRepository;

    @Override
    public RoomsService addService(RoomServiceDto roomServiceDto) {
        RoomsService roomServices = roomServiceRepository.findByName(roomServiceDto.getName());
        if (roomServices != null) {
            throw new RuntimeException("Room Service already exists");
        } else {
            RoomsService roomService = new RoomsService();
            roomService.setName(roomServiceDto.getName());
            roomService.setPrice(roomServiceDto.getPrice());
            roomServiceRepository.save(roomService);
            return roomService;
        }
    }


    @Override
    public RoomsService updateService(RoomServiceDto serviceDto, Long id) {
        RoomsService roomServices = roomServiceRepository.findById(id).orElse(null);
        if (roomServices != null) {
            roomServices.setName(serviceDto.getName());
            roomServices.setPrice(serviceDto.getPrice());
            roomServiceRepository.save(roomServices);
        }
        return null;
    }

    @Override
    public void deleteService(Long id) {
        roomServiceRepository.deleteById(id);

    }

    @Override
    public RoomsService findById(Long id) {
        return roomServiceRepository.findById(id).orElse(null);
    }

    @Override
    public Page<RoomsService> findAllRooms(Pageable pageable) {
        return roomServiceRepository.findAll(pageable);
    }
}
