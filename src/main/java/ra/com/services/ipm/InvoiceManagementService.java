package ra.com.services.ipm;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;
import ra.com.model.constant.STATUS;
import ra.com.model.dto.BookRoomDto.RoomDto;
import ra.com.model.entity.Customer;
import ra.com.model.entity.Invoice;
import ra.com.model.entity.Reservation;
import ra.com.model.entity.Room;
import ra.com.repositories.IInvoiceManagementRepository;
import ra.com.services.IInvoiceService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InvoiceManagementService implements IInvoiceService {
     private final IInvoiceManagementRepository invoiceRepository;

     private final RoomService roomService;

     private final ReservationService reservationService;

     private final CustomerService customerService;


    @Override
    public void payInvoice(Long ReservationId) {
        //lấy hóa đơn từ reservationId
        Invoice invoice = invoiceRepository.getInvoicesByReservationId(ReservationId);

        //Tính tổng tiền
        double totalAmount = invoice.getTotalAmount();

        //thanh toán
        if(totalAmount <= 0){
            throw new IllegalArgumentException("Số tiền thanh toán phải lớn hơn 0");
        }


        // cập nhật trạng thái phòng

        Room room = roomService.getRoomsByReservationId(ReservationId);
        room.setReservations(null);
        roomService.updateRoom(room, ReservationId);

        //cập nhật trạng thái đặt phòng

        Reservation reservation = reservationService.findById(ReservationId);
        reservation.setStatus(STATUS.CHECKOUT);
        reservationService.updateReservation(reservation);
    }

    @Override
    public List<Invoice> getInvoiceHistoryByCustomerId(Customer customer) {
        return invoiceRepository.findAllByReservationCustomerId(customer.getId());

    }
}
