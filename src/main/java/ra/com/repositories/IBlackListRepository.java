package ra.com.repositories;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ra.com.model.entity.BlackListToken;

@Repository
@Transactional
public interface IBlackListRepository extends JpaRepository<BlackListToken, Long> {
    boolean existsByToken(String token);

    @Modifying
    @Query("DELETE FROM BlackListToken b where b.isLogin = false ")
    void deleteAllByIsLoginFalse();

}
