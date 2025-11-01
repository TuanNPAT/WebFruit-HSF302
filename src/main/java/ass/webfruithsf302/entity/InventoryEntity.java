package ass.webfruithsf302.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Entity
@Table(name = "inventories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    private ProductEntity product;

    @Column(name = "stock_quantity", nullable = false)
    private int stockQuantity;

    @Column(name = "reserved_quantity", nullable = false)
    private int reservedQuantity; // số lượng đã đặt nhưng chưa giao

    @Column(name = "last_updated", nullable = false)
    private LocalDate lastUpdated;

    @PrePersist
    @PreUpdate
    public void updateTime() {
        lastUpdated = LocalDate.now();
    }

    public int getAvailableStock() {
        return stockQuantity - reservedQuantity;
    }
}
