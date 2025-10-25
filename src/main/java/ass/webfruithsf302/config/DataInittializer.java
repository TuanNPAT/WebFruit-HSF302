package ass.webfruithsf302.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.entity.OrderItemEntity;
import ass.webfruithsf302.entity.RoleEntity;
import ass.webfruithsf302.entity.UserEntity;
import ass.webfruithsf302.service.OrderItemService;
import ass.webfruithsf302.service.OrderService;
import ass.webfruithsf302.service.RoleService;
import ass.webfruithsf302.service.UserService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataInittializer implements CommandLineRunner {
    @Autowired
     private OrderService orderService;

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private OrderItemService orderItemService;

    @Override
    public void run(String... args) throws Exception {
        // ========== TẠO ROLES ==========
        RoleEntity role1 = new RoleEntity();
        RoleEntity role2 = new RoleEntity();
        RoleEntity role3 = new RoleEntity();

        role1.setRoleName("ADMIN");
        role2.setRoleName("STAFF");
        role3.setRoleName("CUSTOMER");

        roleService.addRole(role1);
        roleService.addRole(role2);
        roleService.addRole(role3);

        // ========== TẠO USERS ==========
        // Admin
        UserEntity user1 = new UserEntity();
        user1.setFullName("Nguyễn Văn Admin");
        user1.setEmail("admin@fruitstore.com");
        user1.setPassword("admin123"); // Nên mã hóa BCrypt trong thực tế
        user1.setPhone("0901234567");
        user1.setAddress("123 Nguyễn Huệ, Quận 1, TP.HCM");
        user1.setRole(role1);
        userService.addUser(user1);

        // Staff
        UserEntity user2 = new UserEntity();
        user2.setFullName("Trần Thị Thu");
        user2.setEmail("staff@fruitstore.com");
        user2.setPassword("staff123");
        user2.setPhone("0902345678");
        user2.setAddress("456 Lê Lợi, Quận 3, TP.HCM");
        user2.setRole(role2);
        userService.addUser(user2);

        // Customer 1
        UserEntity user3 = new UserEntity();
        user3.setFullName("Lê Văn Khách");
        user3.setEmail("khach01@gmail.com");
        user3.setPassword("khach123");
        user3.setPhone("0903456789");
        user3.setAddress("789 Võ Văn Tần, Quận 3, TP.HCM");
        user3.setRole(role3);
        userService.addUser(user3);

        // Customer 2
        UserEntity user4 = new UserEntity();
        user4.setFullName("Phạm Thị Lan");
        user4.setEmail("lan.pham@gmail.com");
        user4.setPassword("lan123");
        user4.setPhone("0904567890");
        user4.setAddress("321 Trần Hưng Đạo, Quận 5, TP.HCM");
        user4.setRole(role3);
        userService.addUser(user4);

        // Customer 3
        UserEntity user5 = new UserEntity();
        user5.setFullName("Hoàng Minh Tuấn");
        user5.setEmail("tuan.hoang@gmail.com");
        user5.setPassword("tuan123");
        user5.setPhone("0905678901");
        user5.setAddress("654 Hai Bà Trưng, Quận 1, TP.HCM");
        user5.setRole(role3);
        userService.addUser(user5);

        // Customer 4
        UserEntity user6 = new UserEntity();
        user6.setFullName("Đặng Thị Mai");
        user6.setEmail("mai.dang@gmail.com");
        user6.setPassword("mai123");
        user6.setPhone("0906789012");
        user6.setAddress("111 Pasteur, Quận 3, TP.HCM");
        user6.setRole(role3);
        userService.addUser(user6);

        // ========== TẠO ORDERS & ORDER ITEMS ==========

        // Order 1 - Khách hàng 1 - Đã hoàn thành
        OrderEntity order1 = new OrderEntity();
        order1.setUser(user3);
        order1.setOrderDate(LocalDateTime.now().minusDays(10));
        order1.setTotalPrice(new BigDecimal("450000"));
        order1.setStatus("FINISHED");
        order1.setShippingAddress("789 Võ Văn Tần, Quận 3, TP.HCM");
        order1.setCreatedAt(LocalDateTime.now().minusDays(10));
        orderService.addOrder(order1);

        OrderItemEntity item1_1 = new OrderItemEntity();
        item1_1.setOrder(order1);
        item1_1.setProductID(1L); // Táo Fuji
        item1_1.setQuantity(2);
        item1_1.setUnitPrice(new BigDecimal("120000"));
        orderItemService.addOderItem(item1_1);

        OrderItemEntity item1_2 = new OrderItemEntity();
        item1_2.setOrder(order1);
        item1_2.setProductID(3L); // Xoài cát Hòa Lộc
        item1_2.setQuantity(3);
        item1_2.setUnitPrice(new BigDecimal("70000"));
        orderItemService.addOderItem(item1_2);

        // Order 2 - Khách hàng 2 - Đang giao hàng
        OrderEntity order2 = new OrderEntity();
        order2.setUser(user4);
        order2.setOrderDate(LocalDateTime.now().minusDays(3));
        order2.setTotalPrice(new BigDecimal("620000"));
        order2.setStatus("SHIPPED");
        order2.setShippingAddress("321 Trần Hưng Đạo, Quận 5, TP.HCM");
        order2.setCreatedAt(LocalDateTime.now().minusDays(3));
        orderService.addOrder(order2);

        OrderItemEntity item2_1 = new OrderItemEntity();
        item2_1.setOrder(order2);
        item2_1.setProductID(2L); // Cam sành
        item2_1.setQuantity(5);
        item2_1.setUnitPrice(new BigDecimal("50000"));
        orderItemService.addOderItem(item2_1);

        OrderItemEntity item2_2 = new OrderItemEntity();
        item2_2.setOrder(order2);
        item2_2.setProductID(5L); // Bưởi da xanh
        item2_2.setQuantity(2);
        item2_2.setUnitPrice(new BigDecimal("85000"));
        orderItemService.addOderItem(item2_2);

        OrderItemEntity item2_3 = new OrderItemEntity();
        item2_3.setOrder(order2);
        item2_3.setProductID(7L); // Dâu tây Đà Lạt
        item2_3.setQuantity(3);
        item2_3.setUnitPrice(new BigDecimal("80000"));
        orderItemService.addOderItem(item2_3);

        // Order 3 - Khách hàng 3 - Đã thanh toán
        OrderEntity order3 = new OrderEntity();
        order3.setUser(user5);
        order3.setOrderDate(LocalDateTime.now().minusDays(1));
        order3.setTotalPrice(new BigDecimal("350000"));
        order3.setStatus("PAID");
        order3.setShippingAddress("654 Hai Bà Trưng, Quận 1, TP.HCM");
        order3.setCreatedAt(LocalDateTime.now().minusDays(1));
        orderService.addOrder(order3);

        OrderItemEntity item3_1 = new OrderItemEntity();
        item3_1.setOrder(order3);
        item3_1.setProductID(4L); // Nho Mỹ
        item3_1.setQuantity(2);
        item3_1.setUnitPrice(new BigDecimal("150000"));
        orderItemService.addOderItem(item3_1);

        OrderItemEntity item3_2 = new OrderItemEntity();
        item3_2.setOrder(order3);
        item3_2.setProductID(6L); // Dưa hấu
        item3_2.setQuantity(1);
        item3_2.setUnitPrice(new BigDecimal("50000"));
        orderItemService.addOderItem(item3_2);

        // Order 4 - Khách hàng 1 - Đang chờ xử lý
        OrderEntity order4 = new OrderEntity();
        order4.setUser(user3);
        order4.setOrderDate(LocalDateTime.now());
        order4.setTotalPrice(new BigDecimal("280000"));
        order4.setStatus("PENDING");
        order4.setShippingAddress("789 Võ Văn Tần, Quận 3, TP.HCM");
        order4.setCreatedAt(LocalDateTime.now());
        orderService.addOrder(order4);

        OrderItemEntity item4_1 = new OrderItemEntity();
        item4_1.setOrder(order4);
        item4_1.setProductID(8L); // Sầu riêng Monthong
        item4_1.setQuantity(1);
        item4_1.setUnitPrice(new BigDecimal("280000"));
        orderItemService.addOderItem(item4_1);

        // Order 5 - Khách hàng 2 - Đã hủy
        OrderEntity order5 = new OrderEntity();
        order5.setUser(user4);
        order5.setOrderDate(LocalDateTime.now().minusDays(7));
        order5.setTotalPrice(new BigDecimal("190000"));
        order5.setStatus("CANCELED");
        order5.setShippingAddress("321 Trần Hưng Đạo, Quận 5, TP.HCM");
        order5.setCreatedAt(LocalDateTime.now().minusDays(7));
        orderService.addOrder(order5);

        OrderItemEntity item5_1 = new OrderItemEntity();
        item5_1.setOrder(order5);
        item5_1.setProductID(9L); // Thanh long ruột đỏ
        item5_1.setQuantity(4);
        item5_1.setUnitPrice(new BigDecimal("35000"));
        orderItemService.addOderItem(item5_1);

        OrderItemEntity item5_2 = new OrderItemEntity();
        item5_2.setOrder(order5);
        item5_2.setProductID(10L); // Măng cụt
        item5_2.setQuantity(1);
        item5_2.setUnitPrice(new BigDecimal("50000"));
        orderItemService.addOderItem(item5_2);

        // Order 6 - Khách hàng 4 - Đang chờ thanh toán
        OrderEntity order6 = new OrderEntity();
        order6.setUser(user6);
        order6.setOrderDate(LocalDateTime.now().minusHours(5));
        order6.setTotalPrice(new BigDecimal("565000"));
        order6.setStatus("PENDING");
        order6.setShippingAddress("111 Pasteur, Quận 3, TP.HCM");
        order6.setCreatedAt(LocalDateTime.now().minusHours(5));
        orderService.addOrder(order6);

        OrderItemEntity item6_1 = new OrderItemEntity();
        item6_1.setOrder(order6);
        item6_1.setProductID(1L); // Táo Fuji
        item6_1.setQuantity(3);
        item6_1.setUnitPrice(new BigDecimal("120000"));
        orderItemService.addOderItem(item6_1);

        OrderItemEntity item6_2 = new OrderItemEntity();
        item6_2.setOrder(order6);
        item6_2.setProductID(4L); // Nho Mỹ
        item6_2.setQuantity(1);
        item6_2.setUnitPrice(new BigDecimal("150000"));
        orderItemService.addOderItem(item6_2);

        OrderItemEntity item6_3 = new OrderItemEntity();
        item6_3.setOrder(order6);
        item6_3.setProductID(2L); // Cam sành
        item6_3.setQuantity(2);
        item6_3.setUnitPrice(new BigDecimal("50000"));
        orderItemService.addOderItem(item6_3);

        // Order 7 - Khách hàng 3 - Đã hoàn thành
        OrderEntity order7 = new OrderEntity();
        order7.setUser(user5);
        order7.setOrderDate(LocalDateTime.now().minusDays(15));
        order7.setTotalPrice(new BigDecimal("395000"));
        order7.setStatus("FINISHED");
        order7.setShippingAddress("654 Hai Bà Trưng, Quận 1, TP.HCM");
        order7.setCreatedAt(LocalDateTime.now().minusDays(15));
        orderService.addOrder(order7);

        OrderItemEntity item7_1 = new OrderItemEntity();
        item7_1.setOrder(order7);
        item7_1.setProductID(5L); // Bưởi da xanh
        item7_1.setQuantity(3);
        item7_1.setUnitPrice(new BigDecimal("85000"));
        orderItemService.addOderItem(item7_1);

        OrderItemEntity item7_2 = new OrderItemEntity();
        item7_2.setOrder(order7);
        item7_2.setProductID(3L); // Xoài cát Hòa Lộc
        item7_2.setQuantity(2);
        item7_2.setUnitPrice(new BigDecimal("70000"));
        orderItemService.addOderItem(item7_2);

    }
}
