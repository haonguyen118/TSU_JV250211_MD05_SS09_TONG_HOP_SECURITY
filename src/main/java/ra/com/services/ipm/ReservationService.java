package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;
import ra.com.model.constant.STATUS;
import ra.com.model.dto.reservation.ReservationResponse;
import ra.com.model.entity.Customer;
import ra.com.model.entity.Reservation;
import ra.com.model.entity.Room;
import ra.com.repositories.IReservationRepository;
import ra.com.security.principal.CustomUserDetails;
import ra.com.services.IReservationService;
import ra.com.services.IRoomService;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
public class ReservationService implements IReservationService {

    private final IReservationRepository reservationRepository;

    private final IRoomService roomService;

    @Override
    public ReservationResponse bookRoom(Long roomId, @AuthenticationPrincipal CustomUserDetails customUserDetails) {
        Room room = roomService.findById(roomId);
        if (room != null && room.getReservations() != null) {
            throw new IllegalArgumentException("Phòng đang KHÔNG trống");
        } else {
            Reservation reservation = new Reservation();
            reservation.setCustomer(customUserDetails.getCustomer());
            reservation.setRoom(room);
            reservation.setStatus(STATUS.PENDING);
            reservationRepository.save(reservation);
            return ReservationResponse.builder()
                    .customerName(reservation.getCustomer().getName())
                    .roomName(reservation.getRoom().getRoomName())
                    .status(reservation.getStatus())
                    .build();
        }
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        Reservation reservationUpdate =findById(reservation.getId());
        if (reservationUpdate != null) {
            reservation.setStatus(reservation.getStatus());
            reservation.setRoom(reservation.getRoom());
            reservation.setCustomer(reservation.getCustomer());
            reservationRepository.save(reservation);
        }
        return null;
    }

    @Override
    public Reservation findById(Long reservationId) {
        return reservationRepository.findById(reservationId).orElse(null);
    }

    @Override
    public Reservation findByRoomId(Long roomId) {
        return reservationRepository.findById(roomId).orElse(null);
    }

    @Override
    public Reservation cancelRoom(Long id) {
        Reservation reservation = reservationRepository.findById(id).orElse(null);
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation not found");
        } else {
            if (reservation.getStatus() == STATUS.PENDING) {
                reservation.setStatus(STATUS.CANCELLED);
                return reservationRepository.save(reservation);
            } else {
                throw new IllegalArgumentException("không thể hủy phòng");
            }

        }
    }


    @Override
    public Page<Reservation> getReservations(Pageable pageable) {
        return reservationRepository.findAll(pageable);
    }



    @Override
    public Reservation confirmReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id).orElse(null);
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation not found");
        } else {
            if (reservation.getStatus() == STATUS.PENDING) {
                reservation.setStatus(STATUS.CONFIRMED);
              return  reservationRepository.save(reservation);
            }else {
                throw new IllegalArgumentException("Phòng đang có khách đặt, không thể xác  nhận đặt phòng mới");
            }

        }
    }

}
