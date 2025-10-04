package ra.com.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ra.com.model.dto.ResponseWrapper;
import ra.com.model.dto.reservation.ReservationResponse;
import ra.com.model.entity.Customer;
import ra.com.model.entity.Reservation;
import ra.com.security.principal.CustomUserDetails;
import ra.com.services.IReservationService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    private final IReservationService reservationService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public Page<Reservation> findAll(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        return reservationService.getReservations(pageable);
    }

    @PostMapping("/book")
    @PreAuthorize("hasAnyAuthority('ROLE_USER')")
    public ResponseEntity<?> bookRoom(Long roomId, @AuthenticationPrincipal CustomUserDetails customUserDetails ) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(reservationService.bookRoom(roomId, customUserDetails))
                        .build()
        );
    }

    @PutMapping("/cancel/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<?> cancelReservation(@PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(reservationService.cancelRoom(id))
                        .build()
        );
    }

    @PatchMapping("/confirm/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> confirmReservation(@PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(reservationService.confirmReservation(id))
                        .build()
        );
    }
}
