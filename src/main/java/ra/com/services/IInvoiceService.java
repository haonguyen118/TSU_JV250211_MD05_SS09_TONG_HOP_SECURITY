package ra.com.services;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import ra.com.model.entity.Customer;
import ra.com.model.entity.Invoice;

import java.util.List;

public interface IInvoiceService {

    void payInvoice(Long ReservationId);

    List<Invoice> getInvoiceHistoryByCustomerId(@AuthenticationPrincipal Customer customer);
}
