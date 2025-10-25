package ass.webfruithsf302.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ass.webfruithsf302.entity.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {
}
