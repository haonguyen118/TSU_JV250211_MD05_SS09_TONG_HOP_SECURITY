package ra.com.model.dto.customerDto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CustomerDtoLogin {
    private String email;
    private String password;
}
