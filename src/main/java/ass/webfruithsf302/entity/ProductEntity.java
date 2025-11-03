    package ass.webfruithsf302.entity;

    import java.math.BigDecimal;
    import java.time.LocalDate;
    import java.util.ArrayList;
    import java.util.List;

    import jakarta.persistence.*;
    import org.hibernate.annotations.Nationalized;

    import jakarta.validation.constraints.Min;
    import jakarta.validation.constraints.NotBlank;
    import jakarta.validation.constraints.NotNull;
    import jakarta.validation.constraints.PositiveOrZero;
    import jakarta.validation.constraints.Size;
    import lombok.AllArgsConstructor;
    import lombok.Getter;
    import lombok.NoArgsConstructor;
    import lombok.Setter;

    @Entity
    @Table(name = "products")
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public class ProductEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "product_name", nullable = false, length = 50)
        @Nationalized
        @NotBlank
        @Size(max = 50)
        private String name;

        // SỬA LẠI PHẦN DESCRIPTION - BỎ @Lob
        @Column(name = "description", columnDefinition = "NVARCHAR(MAX)")
        @Nationalized
        private String description;

        @Column(name = "price", nullable = false, precision = 10, scale = 2)
        @NotNull
        @PositiveOrZero
        private BigDecimal price;

        @Column(name = "stock", nullable = false)
        @Min(0)
        private int stock;

        @Column(name = "image_url", length = 500)
        @Size(max = 500)
        private String imageURL;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "category_id")
        @NotNull
        private CategoryEntity category;

        @Column(name = "created_at")
        private LocalDate createdAt;

        @Column(name = "updated_at")
        private LocalDate updatedAt;

        // THÊM orphanRemoval = true
        @OneToOne(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
        private InventoryEntity inventory;

        @PrePersist
        public void onCreate() {
            createdAt = LocalDate.now();
            updatedAt = LocalDate.now();
        }

        @PreUpdate
        public void onUpdate() {
            updatedAt = LocalDate.now();
        }

        // THÊM cascade = CascadeType.ALL và orphanRemoval = true
        @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<CartItemEntity> cartItems = new ArrayList<>();

        @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<ReviewEntity> reviews = new ArrayList<>();

        @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<OrderItemEntity> orderItems = new ArrayList<>();

        // Helper method để xử lý quan hệ two-way
        public void setInventory(InventoryEntity inventory) {
            this.inventory = inventory;
            if (inventory != null) {
                inventory.setProduct(this);
            }
        }
    }