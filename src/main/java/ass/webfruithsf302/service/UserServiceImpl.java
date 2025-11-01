package ass.webfruithsf302.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired private UserRepository userRepository;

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
}
