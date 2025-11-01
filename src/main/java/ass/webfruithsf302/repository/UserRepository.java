package ass.webfruithsf302.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ass.webfruithsf302.entity.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {
     UserEntity findByPhoneAndPassword(String phone, String password);
     UserEntity findByPhone(String phone);
     UserEntity findByEmailAndPassword(String email, String password);
     UserEntity findByEmail(String email);


}
