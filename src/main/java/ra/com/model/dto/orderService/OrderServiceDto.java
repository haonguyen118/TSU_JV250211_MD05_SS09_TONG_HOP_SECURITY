package ra.com.model.dto.orderService;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class OrderServiceDto {
    private long reservationId;
    private long roomServicesId;
    private int quantity;
}
