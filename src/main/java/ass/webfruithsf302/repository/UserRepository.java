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
     UserEntity findByPhone(String phone);

     UserEntity findByPhoneAndPasswordAndDeletedFalse(String phone, String password);

     Page<UserEntity> findByDeletedFalse(Pageable pageable);

     Page<UserEntity> findByDeletedFalseAndFullNameContainingIgnoreCaseOrPhoneContainingIgnoreCase(
             String fullName, String phone, Pageable pageable);

     Page<UserEntity> findAllByFullNameContainingIgnoreCaseOrPhoneContainingIgnoreCase(
             String fullName, String phone, Pageable pageable);

     Long countByDeletedFalse();


}
