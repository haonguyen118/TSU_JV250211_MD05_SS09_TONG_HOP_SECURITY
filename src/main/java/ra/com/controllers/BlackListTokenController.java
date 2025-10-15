package ra.com.controllers;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.com.security.jwt.JwtService;
import ra.com.security.jwt.JwtTokenFilter;
import ra.com.services.IBlackListService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class BlackListTokenController {

    private final IBlackListService blackListService;

    private final JwtTokenFilter jwtTokenFilter;

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        String token = jwtTokenFilter.getTokenFromRequest(request);
        if (token != null) {
            blackListService.logout(token);
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("token không hợp lệ");
        }
        return  ResponseEntity.ok().body("Đăng xuất thành công");
    }
}
