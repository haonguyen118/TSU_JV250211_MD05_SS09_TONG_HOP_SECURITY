package ra.com.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.com.model.dto.ResponseWrapper;
import ra.com.model.dto.roomService.RoomServiceDto;
import ra.com.model.entity.RoomsService;
import ra.com.services.IRoomServiceService;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/service")
public class ServiceController {

    public final IRoomServiceService roomServiceService;

    @GetMapping("/findAll")
    public Page<RoomsService> findAllRoomService(Pageable pageable) {
        return roomServiceService.findAllRooms(pageable);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addRoomService(@RequestBody RoomServiceDto roomServiceDto) {
        RoomsService roomService = roomServiceService.addService(roomServiceDto);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(roomService)
                        .build()
        );
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editRoomService(@RequestBody RoomServiceDto roomServiceDto, @PathVariable Long id) {
        RoomsService roomsService = roomServiceService.updateService(roomServiceDto,id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                .status(HttpStatus.OK)
                .code(200)
                .data(roomsService)
                .build()
        );

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRoomService(@PathVariable Long id) {
        roomServiceService.deleteService(id);
        return ResponseEntity.ok().body("Xóa thành công");
    }
}
