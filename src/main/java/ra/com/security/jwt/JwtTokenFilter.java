package ra.com.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import ra.com.security.principal.CustomUserDetailsService;
import ra.com.services.IBlackListService;

import java.io.IOException;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtTokenFilter extends OncePerRequestFilter {

    private final IBlackListService blackListService;

    private final JwtService jwtService;

    private final CustomUserDetailsService customUserDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = getTokenFromRequest(request);
            if (token != null && jwtService.validateToken(token)) {

                // kiểm tra xem token có trong blackList không

                if(blackListService.isTokenInBlackList(token)) {
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "tài khoản đã logout, vui lòng đăng nhập lại.");
                    return;
                }
                // giải mã và lấy email từ subject trong token
                String email = jwtService.getSubjectFromToken(token);

                // lấy thời gian hết hạn token

                Date expiration = jwtService.getExpirationFromToken(token);
                if(expiration.before(new Date())) {
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "token expired");
                }

                // tìm ra đối tượng UserDetails

                UserDetails userDetails = customUserDetailsService.loadUserByUsername(email);

                //Xác thực thông qua UserDetails tạo ra đối tượng Authentication

                Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // lưu vào securityContextHolder

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }catch (Exception ex){
            ex.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "có lỗi xảy ra trong xác thực");
            return;
        }
        // gọi filter chain để các bộ lọc tiếp theo được thực thi
        filterChain.doFilter(request, response);
    }

    public String getTokenFromRequest(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        return null;
    }
}
