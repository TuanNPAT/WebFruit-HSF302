package ass.webfruithsf302.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "OrderItems")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OrderItemID")
    private Long orderItemID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OrderID")
    @NotNull
    private OrderEntity order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ProductID")
    @NotNull
    private ProductEntity product;

    @Column(name = "Quantity", nullable = false)
    @Min(1)
    private int quantity;

    @Column(name = "UnitPrice", nullable = false)
    @NotNull
    @PositiveOrZero
    private BigDecimal unitPrice;
}
