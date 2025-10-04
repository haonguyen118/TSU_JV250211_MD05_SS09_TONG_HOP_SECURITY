package ra.com.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import ra.com.security.exception.AccessDenied;
import ra.com.security.exception.JwtEntryPoint;
import ra.com.security.jwt.JwtTokenFilter;
import ra.com.security.principal.CustomUserDetailsService;



@Configuration // đánh dấu một lớp là lớp cấu hình, có thể chứa các @Bean để spring quét qua
@EnableWebSecurity //kích hoạt chức năng bảo mật của Spring Security
@EnableMethodSecurity(prePostEnabled = true) // cấu hình phân quyền ở controller
// trong đó có phương thức @PreAuthorize
                    //Kiểm tra quyền trước khi thực hiện goi phương thức
                    // Dùng kiểm tra các quyền truy cập đơn giản
// phương thức @PostAuthorize
                    // kiểm tra quyền sau khi phương thức được gọi
                    // Dùng kiểm trac ác quyền truy cập phức tạp
//Annotation này sẽ đặt tại phương thức cần kiểm tra quyền truy cập. Sử dụng trong các trường hợp đặc biệt
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtEntryPoint jwtEntryPoint;

    private final CustomUserDetailsService customUserDetailsService;

    private final JwtTokenFilter jwtTokenFilter;

    private final AccessDenied accessDenied;

    //Bean mã hóa mật khẩu
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //Tạo 1 bean cho AuthenticationProvider,
    // sd DaoAu để xác thực người dùng dựa trên thông tin từ customUserDetailsService
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(customUserDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
    }

    //Trả về một authenticationManager từ cấu hình xác thực,
    // cho phép ứng dụng xử lý yêu cầu xác thực
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }


    //Nơi cấu hình quy tắc bảo mật cho ứng dụng
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return
                // vô hiệu hóa bảo vệ CSRF(Cross- Site Request Forgery).
                // Cần thiết cho các ứng dụng API RestFul
                http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(
                        url -> url
                                .requestMatchers("/api/v1/admin/**").hasAuthority("ROLE_ADMIN")
                                .requestMatchers("/api/v1/user/**").hasAuthority("ROLE_USER")
                                .anyRequest().permitAll()
                )
                        // Đăng ký Provider xác thực được định nghĩa trước đó
                .authenticationProvider(authenticationProvider())
                        // Đặt chính sách phiên cho ứng dụng là không có phiên(stateless),
                        // nghĩa là không lưu thông tin phiên người dùng trên server
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                        //xử lý các trường hợp ngoại lệ liên quan đến xác thực và phân quyền
                .exceptionHandling(e->e
                        //Đặt điểm vào cho các yêu cầu không được ủy quyền
                        .authenticationEntryPoint(jwtEntryPoint)
                        //Đặt handler cho các yêu cầu bị từ chối do không có quyền truy cập
                        .accessDeniedHandler(accessDenied)
                )
                        //thêm bộ lọc JWT vào chuỗi bộ lọc xác thực tên người dùng/ mật khẩu
                .addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

}
