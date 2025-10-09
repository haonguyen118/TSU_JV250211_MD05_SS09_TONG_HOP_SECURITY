package ra.com.services.ipm;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;
import ra.com.model.constant.STATUS;
import ra.com.model.dto.BookRoomDto.RoomDto;
import ra.com.model.dto.InvoiceResponse;
import ra.com.model.dto.ResponseWrapper;
import ra.com.model.entity.*;
import ra.com.repositories.IInvoiceManagementRepository;
import ra.com.services.IInvoiceService;
import ra.com.services.IRoomService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InvoiceManagementService implements IInvoiceService {
    private final IInvoiceManagementRepository invoiceRepository;

    private final OrderServiceService orderServiceService;

    private final IRoomService roomService;

    private final ReservationService reservationService;



    @Override
    public ResponseEntity<?> payInvoice(Long ReservationId) {

        //b1: lấy ra thông tin đặt phòng theo Id
        Reservation reservation = reservationService.findById(ReservationId);

        // b2: lấy ra tất cả các dịch vụ phòng đã đặt
        List<OrderService> orderServices = orderServiceService.getOrderServiceByReservatonId(ReservationId);
        //b3: tạo ra biến để tính tổng tiền của dịch vụ phòng(giá *sl)
        Double totalAmountService = orderServices.stream().map(
                orderService -> orderService.getRoomService().getPrice() * orderService.getQuantity()
        ).reduce(0.0, Double::sum);


        //b4: tính tổng tiền = tiền phòng + tiền dịch vụ
        Double totalAmount = reservation.getRoom().getPrice() + totalAmountService;
        //b5: tạo ra đối tượng invoice với các thông tin dã có
        Invoice invoice = new Invoice();
        invoice.setReservation(reservation);
        invoice.setTotalAmount(totalAmount);
        invoice.setCreatedDate(LocalDateTime.now());
        // b6: lưu vào cơ sở dữ liệu
      Invoice newInvoice =invoiceRepository.save(invoice);

        //b7: set lại thông tin phòng và lưu vào cơ sở dữ liệu
        Room room = reservation.getRoom();
        room.setReservations(null);
        room.setEmpty(true);
        roomService.updateRoom(room, room.getId());

        //b8: cập nhật trạng thái reservation đã checkout
        reservation.setStatus(STATUS.CHECKOUT);
        reservationService.updateReservation(reservation);

        InvoiceResponse newInvoiceResponse = new InvoiceResponse();
        newInvoiceResponse.setInvoice(newInvoice);
        newInvoiceResponse.setOrderServices(orderServices);

        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(newInvoiceResponse)
                        .build()
        );

    }
    @Override
    public List<Invoice> getInvoiceHistoryByCustomerId(Customer customer) {
        return invoiceRepository.findAllByReservationCustomerId(customer.getId());

    }
}
