package ra.com.security.jwt;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
// thư viện ghi log thông tin, cảnh báo và
// các hoạt động của ứng dụng, giúp phát hiện
// các hành vi không bình thường hoặc tấn công vào hệ thống
@Slf4j
public class JwtService {

    private Long jwtExpiration = 60000L;

    private String jwtSecret = "haonguyen_118";

    //tạo jwt

    public String generateToken(String email) {
        return Jwts.builder()
                //xác định email của người dùng làm  nội dung chính của token
                .setSubject(email)
                // thời điểm token được phát hành
                .setIssuedAt(new Date(System.currentTimeMillis()))
                // thời điểm hết hạn token
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                // sử dụng thuật toán Hs256 để ký token với bí mật jwtSecret
                .signWith(SignatureAlgorithm.HS256, jwtSecret).compact();
    }

    //giải mã jwt

    public Date getExpirationFromToken(String token) {
        // giải mã và lấy subject trong body ra
        // khởi tạo một đối tượng parser để xử lý token jwt
        return Jwts.parser()
                // chỉ định khóa bí mật được sử dụng để ký token,
                // đảm bảo token được xác minh là hợp lệ
                .setSigningKey(jwtSecret)
                //phân tích token đã cung cấp và trả về một đối tượng Claims,
                // trong đó có chứa thông tin từ token
                .parseClaimsJws(token)
                //lấy nội dung của token từ đối tượng Claims
                .getBody()
                // trả về thời gian hết hạn của token
                .getExpiration();

    }

    public String getSubjectFromToken(String token) {
        // giải mã và lấy subject trong body ra
        // khởi tạo một đối tượng parser để xử lý token jwt
        return Jwts.parser()
                // chỉ định khóa bí mật được sử dụng để ký token,
                // đảm bảo token được xác minh là hợp lệ
                .setSigningKey(jwtSecret)
                //phân tích token đã cung cấp và trả về một đối tượng Claims,
                // trong đó có chứa thông tin từ token
                .parseClaimsJws(token)
                //lấy nội dung của token từ đối tượng Claims
                .getBody()
                // trả về giá trị của thuộc tính subject( trong trường hợp này là email)
                .getSubject();
    }
// validate jwt

    public boolean validateToken(String token) {
        try {
            //parse nếu  lỗi thì sẽ chạy vào phần catch
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
            return true;
        }catch (JwtException | IllegalArgumentException e){
            // hiển thị lỗi trong log ứng dụng
            log.error("Un Authentication {}",e.getMessage());
            return false;
        }
    }

}
