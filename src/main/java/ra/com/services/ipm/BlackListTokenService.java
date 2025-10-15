package ra.com.services.ipm;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ra.com.model.entity.BlackListToken;
import ra.com.repositories.IBlackListRepository;
import ra.com.security.jwt.JwtService;
import ra.com.services.IBlackListService;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BlackListTokenService implements IBlackListService {

    private final IBlackListRepository blackListRepository;
    private final JwtService jwtService;



    @Override
    public BlackListToken logout(String token) {
        if(token == null || token.trim().isEmpty()) {
            throw new IllegalArgumentException("token is null or empty");
        }
       boolean isExists = blackListRepository.existsByToken(token);
       if(!isExists) {
           BlackListToken blackListToken = new BlackListToken();
           blackListToken.setToken(token);
           blackListToken.setLogin(false);
           blackListToken.setCreatedAt(LocalDateTime.now());
           return blackListRepository.save(blackListToken);
        }else {
            throw new RuntimeException("Token is already in blacklist");
        }
    }

    @Override
    public boolean isTokenInBlackList(String token) {
        return blackListRepository.existsByToken(token);
    }





    @Scheduled(cron = "59 59 23 * * ?")
    @Override
    public void deleteTokenFromBlackList() {
        blackListRepository.deleteAllByIsLoginFalse();
        System.out.println("Đã xóa toàn bộ các token có isLogin = false trong blackList");
    }
}
