package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.RoleEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.repository.RoleRepository;
import ass.webfruithsf302.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired private UserRepository userRepository;
    @Autowired private RoleRepository roleRepository;

    // Thêm user mới (mặc định chưa bị xóa)
    @Override
    public void addUser(UserEntity user) {
        user.setDeleted(false);
        userRepository.save(user);
    }

    @Override
    public UserEntity getUserByPhoneAndPassword(String phone, String password) {
        return userRepository.findByPhoneAndPasswordAndDeletedFalse(phone, password);
    }

    @Override
    public UserEntity register(String fullName, String phone, String password) {
        if (isPhoneExists(phone)) {
            throw new RuntimeException("Số điện thoại đã được sử dụng");
        }
        if (!phone.matches("\\d{10}")) {
            throw new RuntimeException("Số điện thoại phải có 10 chữ số!");
        }

        UserEntity newUser = new UserEntity();
        newUser.setFullName(fullName);
        newUser.setPhone(phone);
        newUser.setPassword(password);
        newUser.setDeleted(false);

        return userRepository.save(newUser);
    }

    @Override
    public boolean isPhoneExists(String phone) {
        return userRepository.findByPhone(phone) != null;
    }

    @Override
    public Page<UserEntity> searchUsersByNameOrPhone(String keyword, Pageable pageable) {
        return userRepository.findByDeletedFalseAndFullNameContainingIgnoreCaseOrPhoneContainingIgnoreCase(keyword, keyword, pageable);
    }

    @Override
    public Page<UserEntity> getAllUsers(Pageable pageable) {
        return userRepository.findByDeletedFalse(pageable);
    }

    @Override
    public Long countUsers() {
        return userRepository.countByDeletedFalse();
    }

    @Override
    public UserEntity getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public void updateUser(Long id, UserEntity user, String newPassword) {
        UserEntity existing = userRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setFullName(user.getFullName());
            existing.setEmail(user.getEmail());
            existing.setPhone(user.getPhone());
            existing.setAddress(user.getAddress());

            if (newPassword != null && !newPassword.trim().isEmpty()) {
                existing.setPassword(newPassword);
            }

            if (user.getRole() != null && user.getRole().getRoleID() != null) {
                RoleEntity role = roleRepository.findById(user.getRole().getRoleID())
                        .orElse(null);
                existing.setRole(role);
            }

            userRepository.save(existing);
        }
    }

    // ❌ Xóa cứng (vẫn giữ lại, không nên dùng thường xuyên)
    @Override
    @Transactional
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // 🟡 Xóa mềm user (set deleted = true)
    @Override
    public void softDeleteUser(Long id) {
        UserEntity user = userRepository.findById(id).orElse(null);
        if (user != null) {
            user.setDeleted(true);
            userRepository.save(user);
        }
    }

    // 🟢 Khôi phục user đã xóa (set deleted = false)
    @Override
    public void restoreUser(Long id) {
        UserEntity user = userRepository.findById(id).orElse(null);
        if (user != null) {
            user.setDeleted(false);
            userRepository.save(user);
        }
    }

    // 🧭 Lấy tất cả users (kể cả đã bị xóa)
    @Override
    public Page<UserEntity> getAllUsersForManager(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    // 🔍 Tìm kiếm tất cả (kể cả đã bị xóa)
    @Override
    public Page<UserEntity> searchUsersByNameOrPhoneForManager(String keyword, Pageable pageable) {
        return userRepository.findAllByFullNameContainingIgnoreCaseOrPhoneContainingIgnoreCase(keyword, keyword, pageable);
    }
}
