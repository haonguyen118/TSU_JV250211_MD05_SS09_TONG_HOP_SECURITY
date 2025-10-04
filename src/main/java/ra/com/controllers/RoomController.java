package ra.com.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ra.com.model.dto.BookRoomDto.RoomDto;
import ra.com.model.dto.ResponseWrapper;
import ra.com.model.entity.Room;
import ra.com.security.principal.CustomUserDetails;
import ra.com.services.ipm.CustomerService;
import ra.com.services.ipm.RoomService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin")
public class RoomController {
    private final CustomerService customerService;

    private final RoomService roomService;


    @PatchMapping("/edit_Password")
    public ResponseEntity<?> updatePassword(@RequestParam String oldPassword, @RequestParam String newPassword, @RequestParam String confirmPassword, @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(customerService.updatePassword(userDetails.getCustomer(), oldPassword, newPassword, confirmPassword))
                        .build()
        );
    }

    @GetMapping("/findAllRooms")
    public ResponseEntity<?> getAllRooms(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(roomService.getAllRooms(pageable))
                        .build()
        );
    }

    @PostMapping("/addRoom")
    public ResponseEntity<?> addRoom(@RequestBody RoomDto roomDto) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(roomService.addRoom(roomDto))
                        .build()
        );
    }

    @PutMapping("/editRoom/{id}")
    public ResponseEntity<?> editRoom(@RequestBody Room room, @PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(roomService.updateRoom(room, id))
                        .build()
        );
    }

    @DeleteMapping("/deleteRoom/{id}")
    public ResponseEntity<?> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.ok().body("Đã xóa thành công");
    }
}
