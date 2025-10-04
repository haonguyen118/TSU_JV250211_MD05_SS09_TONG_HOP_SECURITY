package ra.com.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.entity.Invoice;

import java.util.List;

public interface IInvoiceManagementRepository extends JpaRepository<Invoice, Long> {

    Invoice getInvoicesByReservationId(Long ReservationId);

    List<Invoice> findAllByReservationCustomerId(Long customerId);
}
