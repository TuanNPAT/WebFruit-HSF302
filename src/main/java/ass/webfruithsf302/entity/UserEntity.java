package ass.webfruithsf302.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.Nationalized;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UserID")
    private Long userID;

    @Column(name = "FullName", nullable = false, length = 100)
    @Nationalized
    @NotBlank
    @Size(max = 100)
    private String fullName;

    @Column(name = "Email", unique = true, length = 100)
    @Email
    @Size(max = 100)
    private String email;

    @Column(name = "Password", nullable = false, length = 255)
    @Size(min = 3, max = 255, message = "Mật khẩu phải từ 3–255 ký tự")
    private String password;

    @Column(name = "Phone", nullable = false, length = 20)
    @Size(max = 20)
    @NotBlank
    private String phone;

    @Column(name = "Address", length = 255)
    @Nationalized
    @Size(max = 255)
    private String address;

    @ManyToOne
    @JoinColumn(name = "RoleID")
    private RoleEntity role;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    @Column(name = "UpdatedAt")
    private LocalDateTime updatedAt;

    @Column(name = "is_deleted", nullable = false)
    private boolean deleted = false;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ReviewEntity> reviews = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderEntity> orders = new ArrayList<>();


}
