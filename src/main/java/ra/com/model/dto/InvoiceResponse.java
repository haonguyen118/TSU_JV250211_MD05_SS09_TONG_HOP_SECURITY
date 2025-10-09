package ra.com.model.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import ra.com.model.entity.Invoice;
import ra.com.model.entity.OrderService;
import ra.com.model.entity.Room;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class InvoiceResponse {
   private List<OrderService> orderServices;
   private Invoice invoice;
}
