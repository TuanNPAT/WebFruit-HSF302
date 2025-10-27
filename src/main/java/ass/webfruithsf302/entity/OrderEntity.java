package ass.webfruithsf302.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OrderID")
    private Long orderID;

    @ManyToOne
    @JoinColumn(name = "UserID")
    private UserEntity user;

    @Column(name = "OrderDate")
    private LocalDateTime orderDate;

    @Column(name = "TotalPrice", nullable = false)
    private BigDecimal totalPrice;

    @Column(name = "Status", length = 50)
    private String status; // PENDING, PAID, SHIPPED, FINISHED, CANCELED

    @Column(name = "ShippingAddress", length = 255)
    @Nationalized
    private String shippingAddress;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItemEntity> orderItems;

    @PrePersist
    public void onCreate() {
        orderDate = LocalDateTime.now();
        createdAt = LocalDateTime.now();
    }
}
