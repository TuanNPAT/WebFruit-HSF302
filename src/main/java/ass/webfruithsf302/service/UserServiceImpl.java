package ass.webfruithsf302.service;


import ass.webfruithsf302.entity.RoleEntity;
import ass.webfruithsf302.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.repository.UserRepository;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired private UserRepository userRepository;
    @Autowired private RoleRepository roleRepository;

    @Override
    public void addUser(UserEntity user) {
        userRepository.save(user);
    }



    @Override
    public UserEntity getUserByPhoneAndPassword(String phone, String password) {
        return userRepository.findByPhoneAndPassword(phone, password);
    }

    @Override
    public UserEntity register(String fullName, String phone, String password) {
        // Kiểm tra số điện thoại đã tồn tại chưa
        if (isPhoneExists(phone)) {
            throw new RuntimeException("Số điện thoại đã được sử dụng");
        }
        if (!phone.matches("\\d{10}")) {
            throw new RuntimeException("Số điện thoại phải có 10 chữ số!");
        }

        // Tạo user mới
        UserEntity newUser = new UserEntity();
        newUser.setFullName(fullName);
        newUser.setPhone(phone);
        newUser.setPassword(password);

        return userRepository.save(newUser);
    }

    @Override
    public boolean isPhoneExists(String phone) {
        return userRepository.findByPhone(phone) != null;
    }

    @Override
    public Page<UserEntity> searchUsersByNameOrPhone(String keyword, Pageable pageable) {
        return userRepository.findByFullNameOrPhone(keyword, pageable);
    }

    @Override
    public Page<UserEntity> getAllUsers(Pageable pageable) {
        return userRepository.findAllUsersWithRoleOrder(pageable);
    }


    @Override
    public Long countUsers() {
        return userRepository.count();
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

            // Nếu người dùng nhập mật khẩu mới
            if (newPassword != null && !newPassword.trim().isEmpty()) {
                existing.setPassword(newPassword);
            }

            // Cập nhật role
            if (user.getRole() != null && user.getRole().getRoleID() != null) {
                RoleEntity role = roleRepository.findById(user.getRole().getRoleID())
                        .orElse(null);
                existing.setRole(role);
            }

            userRepository.save(existing);
        }
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }


}
