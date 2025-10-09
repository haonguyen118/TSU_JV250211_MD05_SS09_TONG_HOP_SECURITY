package ra.com.services;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import ra.com.model.entity.Customer;
import ra.com.model.entity.Invoice;

import java.util.List;

public interface IInvoiceService {

    ResponseEntity<?> payInvoice(Long ReservationId);

    List<Invoice> getInvoiceHistoryByCustomerId(@AuthenticationPrincipal Customer customer);
}
