package ra.com.model.dto.invoiceManagement;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class invoiceDto {
    private Long reservationId;
    private Double totalAmount;
    private LocalDateTime createdDate;
}
