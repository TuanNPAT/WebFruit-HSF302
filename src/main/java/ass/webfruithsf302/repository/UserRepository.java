package ass.webfruithsf302.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ass.webfruithsf302.entity.UserEntity;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {
     UserEntity findByPhoneAndPassword(String phone, String password);
     UserEntity findByPhone(String phone);

     @Query("SELECT u FROM UserEntity u WHERE LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR u.phone LIKE CONCAT('%', :keyword, '%')")
     List<UserEntity> findByFullNameOrPhone(String keyword);


}
