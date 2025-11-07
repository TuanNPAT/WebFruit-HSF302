package ass.webfruithsf302.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ass.webfruithsf302.entity.UserEntity;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {
     UserEntity findByPhoneAndPassword(String phone, String password);
     UserEntity findByPhone(String phone);

     @Query("SELECT u FROM UserEntity u WHERE LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR u.phone LIKE CONCAT('%', :keyword, '%')")
     Page<UserEntity> findByFullNameOrPhone(@Param("keyword") String keyword, Pageable pageable);


}
