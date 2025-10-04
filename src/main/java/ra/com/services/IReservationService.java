package ra.com.services;

import org.apache.catalina.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import ra.com.model.dto.reservation.ReservationResponse;
import ra.com.model.entity.Customer;
import ra.com.model.entity.Reservation;
import ra.com.model.entity.Room;
import ra.com.security.principal.CustomUserDetails;

public interface IReservationService {

    ReservationResponse bookRoom(Long roomId, @AuthenticationPrincipal CustomUserDetails customUserDetails);

    Reservation cancelRoom(Long id);

    Page<Reservation> getReservations(Pageable pageable);

    Reservation confirmReservation(Long id);

    Reservation findByRoomId(Long roomId);

    Reservation findById(Long reservationId);

    Reservation updateReservation(Reservation reservation);
}
