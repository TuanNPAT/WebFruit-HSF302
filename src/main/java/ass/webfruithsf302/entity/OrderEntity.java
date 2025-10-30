package ass.webfruithsf302.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.Nationalized;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    @NotNull
    private UserEntity user;

    @Column(name = "OrderDate")
    private LocalDateTime orderDate;

    @Column(name = "TotalPrice", nullable = false)
    @NotNull
    @PositiveOrZero
    private BigDecimal totalPrice;

    @Column(name = "Status", length = 50)
    @Size(max = 50)
    private String status; // PENDING, PAID, SHIPPED, FINISHED, CANCELED

    @Column(name = "ShippingAddress", length = 255)
    @Nationalized
    @Size(max = 255)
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
