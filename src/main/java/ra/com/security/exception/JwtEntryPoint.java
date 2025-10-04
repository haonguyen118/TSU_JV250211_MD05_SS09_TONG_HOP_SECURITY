package ra.com.security.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.awt.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtEntryPoint  implements AuthenticationEntryPoint {
    @Override
    // phương thức gọi khi không được ủy quyền
    //HttpServerletRequest: yêu cầu HTTP hiện tại
    //HttpServerletResponse: đối tượng phản hồi Http
    //AuthenticationException: Ngoại lệ xác thực nếu có
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        // đặt tiêu đề cho phản hồi
        response.setHeader("message", "Unauthorized");
        //Đặt loại nội dung cho phản hồi là JSON
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        // Đặt trạng thái
        response.setStatus(401);

        Map<String, Object> map = new HashMap<>();
        map.put("status", "Unauthorized");
        map.put("code", 401);
        map.put("message", authException.getMessage());
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(response.getOutputStream(),map);


    }
}
