package ra.com.model.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import ra.com.services.ipm.RoomService;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "order_service")
public class OrderService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;
    @ManyToOne
    @JoinColumn(name = "roomService_id")
    private RoomsService roomService;
    private Integer quantity;
    @JsonFormat(shape =  JsonFormat.Shape.STRING,pattern = "yyyy-MM-dd")
    private LocalDateTime createdDate;
}
