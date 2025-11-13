package ass.webfruithsf302.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.UserEntity;

@Service
public interface UserService {
    public void addUser(UserEntity user);
    public UserEntity getUserByPhoneAndPassword(String phone, String password);
    public UserEntity register(String fullName, String phone, String password);
    public boolean isPhoneExists(String phone);
    Page<UserEntity> searchUsersByNameOrPhone(String keyword, Pageable pageable);
    Page<UserEntity> getAllUsers(Pageable pageable);
    public Long countUsers();
    public UserEntity getUserById(Long id);
    public void updateUser(Long id, UserEntity user, String newPassword);
    void deleteUser(Long id);
    void softDeleteUser(Long id);
    void restoreUser(Long id);
    Page<UserEntity> getAllUsersForManager(Pageable pageable);
    Page<UserEntity> searchUsersByNameOrPhoneForManager(String keyword, Pageable pageable);
}
