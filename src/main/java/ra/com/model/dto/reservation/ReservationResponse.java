package ra.com.model.dto.reservation;

import lombok.*;
import ra.com.model.constant.STATUS;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ReservationResponse {
    private String customerName;
    private String roomName;
    private STATUS status;

}
