package ra.com.model.dto.customerDto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CustomerDtoRegister {
    private String name;
    private String email;
    private String password;
    private String phoneNumber;
}
