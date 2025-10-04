package ra.com.model.dto.BookRoomDto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class RoomDto {
    private String roomName;
    private String type;
    private Double price;
}
