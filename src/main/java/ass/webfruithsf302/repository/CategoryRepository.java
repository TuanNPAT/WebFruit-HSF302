package ass.webfruithsf302.repository;

import ass.webfruithsf302.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity,Long> {
    List<CategoryEntity> findAllByNameContainingIgnoreCase(String name);

    // Cho các phần khác: chỉ lấy categories chưa bị xóa
    List<CategoryEntity> findByDeletedFalse();

    // Cho các phần khác: tìm kiếm chỉ trong categories chưa bị xóa
    List<CategoryEntity> findByNameContainingIgnoreCaseAndDeletedFalse(String name);

    // Cho manager: tìm kiếm tất cả categories (cả đã xóa và chưa xóa)
    List<CategoryEntity> findByNameContainingIgnoreCase(String name);

    Long countByDeletedFalse();

}
