package ra.com.services;

import ra.com.model.entity.BlackListToken;

public interface IBlackListService {

    boolean isTokenInBlackList(String token);

    void deleteTokenFromBlackList();

    BlackListToken logout(String token);
}
