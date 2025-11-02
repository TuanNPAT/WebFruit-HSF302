package ass.webfruithsf302.service;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.UserEntity;

import java.util.List;

@Service
public interface UserService {
    public void addUser(UserEntity user);
    public UserEntity getUserByPhoneAndPassword(String phone, String password);
    public UserEntity register(String fullName, String phone, String password);
    public boolean isPhoneExists(String phone);
    public List<UserEntity> searchUsersByNameOrPhone(String keyword);
    public List<UserEntity> getAllUsers();
    public Long countUsers();

}
