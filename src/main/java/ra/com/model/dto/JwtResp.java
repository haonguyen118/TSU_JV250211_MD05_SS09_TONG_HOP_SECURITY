package ra.com.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import ra.com.model.entity.Customer;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class JwtResp {
    private String token;
    @Builder.Default
    private String type = "Bearer";
    private Customer customer;
}