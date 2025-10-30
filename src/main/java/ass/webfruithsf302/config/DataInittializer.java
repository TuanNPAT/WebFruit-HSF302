package ass.webfruithsf302.config;


import ass.webfruithsf302.entity.*;
import ass.webfruithsf302.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataInittializer implements CommandLineRunner {
    @Autowired
    private CartItemService cartItemService;

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderItemService orderItemService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private ProductService productService;

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;



    @Override
    public void run(String... args) throws Exception {
        // ========== TẠO CATEGORIES ==========
        CategoryEntity category1 = new CategoryEntity();
        category1.setName("Trái cây nhiệt đới");
        category1.setDescription("Các loại trái cây nhiệt đới tươi ngon");
        categoryService.addCategory(category1);

        CategoryEntity category2 = new CategoryEntity();
        category2.setName("Trái cây nhập khẩu");
        category2.setDescription("Trái cây nhập khẩu chất lượng cao");
        categoryService.addCategory(category2);

        CategoryEntity category3 = new CategoryEntity();
        category3.setName("Trái cây theo mùa");
        category3.setDescription("Trái cây đặc sản theo mùa");
        categoryService.addCategory(category3);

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
        user1.setPassword("admin123");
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

        // ========== TẠO PRODUCTS ==========
        // Product 1
        ProductEntity product1 = new ProductEntity();
        product1.setName("Xoài cát Hòa Lộc");
        product1.setDescription("Xoài cát Hòa Lộc thơm ngon, ngọt thanh");
        product1.setPrice(new BigDecimal("120000"));
        product1.setStock(50);
        product1.setImageURL("https://cdn.tgdd.vn/Files/2017/12/03/1047079/nguon-goc-xoai-cat-hoa-loc-va-cach-chon-xoai-cat-hoa-loc-tuoi-ngon-202302251347125690.jpg");
        product1.setCategory(category1);
        productService.addProduct(product1);

        // Product 2
        ProductEntity product2 = new ProductEntity();
        product2.setName("Sầu riêng Monthong");
        product2.setDescription("Sầu riêng Monthong Thái Lan thơm béo");
        product2.setPrice(new BigDecimal("280000"));
        product2.setStock(30);
        product2.setImageURL("https://bizweb.dktcdn.net/100/482/702/products/8.jpg?v=1692802671983");
        product2.setCategory(category2);
        productService.addProduct(product2);

        // Product 3
        ProductEntity product3 = new ProductEntity();
        product3.setName("Măng cụt Bến Tre");
        product3.setDescription("Măng cụt Bến Tre ngọt thanh, múi trắng");
        product3.setPrice(new BigDecimal("85000"));
        product3.setStock(80);
        product3.setImageURL("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ9uF2eLlaQnDDS3He0k0AA2_lIKTgmE50w9w&s");
        product3.setCategory(category1);
        productService.addProduct(product3);

        // Product 4
        ProductEntity product4 = new ProductEntity();
        product4.setName("Chôm chôm Nhãn");
        product4.setDescription("Chôm chôm Nhãn giòn ngọt, ít hạt");
        product4.setPrice(new BigDecimal("70000"));
        product4.setStock(60);
        product4.setImageURL("https://thuyanhfruits.com/wp-content/uploads/2021/02/unnamed.png");
        product4.setCategory(category1);
        productService.addProduct(product4);

        // Product 5
        ProductEntity product5 = new ProductEntity();
        product5.setName("Táo Envy Mỹ");
        product5.setDescription("Táo Envy Mỹ giòn ngọt, vỏ đỏ hồng");
        product5.setPrice(new BigDecimal("150000"));
        product5.setStock(40);
        product5.setImageURL("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSaWiMxutoKPccAvQoUTNVWwj1MLDgbCYoVtg&s");
        product5.setCategory(category2);
        productService.addProduct(product5);

        // Product 6
        ProductEntity product6 = new ProductEntity();
        product6.setName("Nho xanh không hạt");
        product6.setDescription("Nho xanh không hạt Úc giòn ngọt");
        product6.setPrice(new BigDecimal("180000"));
        product6.setStock(35);
        product6.setImageURL("https://hoaquafuji.com/storage/app/media/nho-xanh-khong-hat-my-bao-tien-1-kg-fuji-7.jpg");
        product6.setCategory(category2);
        productService.addProduct(product6);

        // Product 7
        ProductEntity product7 = new ProductEntity();
        product7.setName("Cam sành");
        product7.setDescription("Cam sành Hà Giang ngọt mát, nhiều nước");
        product7.setPrice(new BigDecimal("50000"));
        product7.setStock(100);
        product7.setImageURL("https://bizweb.dktcdn.net/thumb/1024x1024/100/478/273/products/tom-mart-cam-sanh.jpg?v=1706775558450");
        product7.setCategory(category3);
        productService.addProduct(product7);

        // Product 8
        ProductEntity product8 = new ProductEntity();
        product8.setName("Bưởi da xanh");
        product8.setDescription("Bưởi da xanh Bến Tre ngọt thanh");
        product8.setPrice(new BigDecimal("80000"));
        product8.setStock(45);
        product8.setImageURL("https://thiensafoods.com/upload/elfinder/Nong%20San/Buoi%20da%20xanh%20ruot%20do%20ben%20tre.jpg");
        product8.setCategory(category1);
        productService.addProduct(product8);

        // Product 9
        ProductEntity product9 = new ProductEntity();
        product9.setName("Ổi không hạt");
        product9.setDescription("Ổi không hạt giòn ngọt, ít hạt");
        product9.setPrice(new BigDecimal("35000"));
        product9.setStock(70);
        product9.setImageURL("https://giongcay.net/uploads/products/cach-nhan-giong-oi-khong-hat.jpg");
        product9.setCategory(category1);
        productService.addProduct(product9);

        // Product 10
        ProductEntity product10 = new ProductEntity();
        product10.setName("Dừa xiêm");
        product10.setDescription("Dừa xiêm Bến Tre mát lạnh, ngọt thanh");
        product10.setPrice(new BigDecimal("25000"));
        product10.setStock(90);
        product10.setImageURL("https://foody24h.vn/uploads/services/dua-xiem-xanh-1023-2021-09-07.jpg");
        product10.setCategory(category1);
        productService.addProduct(product10);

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
        item1_1.setProduct(product1); // Xoài cát Hòa Lộc
        item1_1.setQuantity(2);
        item1_1.setUnitPrice(new BigDecimal("120000"));
        orderItemService.addOderItem(item1_1);

        OrderItemEntity item1_2 = new OrderItemEntity();
        item1_2.setOrder(order1);
        item1_2.setProduct(product4); // Chôm chôm Nhãn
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
        item2_1.setProduct(product9); // Ổi không hạt
        item2_1.setQuantity(5);
        item2_1.setUnitPrice(new BigDecimal("50000"));
        orderItemService.addOderItem(item2_1);

        OrderItemEntity item2_2 = new OrderItemEntity();
        item2_2.setOrder(order2);
        item2_2.setProduct(product3); // Măng cụt Bến Tre
        item2_2.setQuantity(2);
        item2_2.setUnitPrice(new BigDecimal("85000"));
        orderItemService.addOderItem(item2_2);

        OrderItemEntity item2_3 = new OrderItemEntity();
        item2_3.setOrder(order2);
        item2_3.setProduct(product8); // Bưởi da xanh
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
        item3_1.setProduct(product5); // Táo Envy Mỹ
        item3_1.setQuantity(2);
        item3_1.setUnitPrice(new BigDecimal("150000"));
        orderItemService.addOderItem(item3_1);

        OrderItemEntity item3_2 = new OrderItemEntity();
        item3_2.setOrder(order3);
        item3_2.setProduct(product7); // Cam sành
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
        item4_1.setProduct(product2); // Sầu riêng Monthong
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
        item5_1.setProduct(product9); // Ổi không hạt
        item5_1.setQuantity(4);
        item5_1.setUnitPrice(new BigDecimal("35000"));
        orderItemService.addOderItem(item5_1);

        OrderItemEntity item5_2 = new OrderItemEntity();
        item5_2.setOrder(order5);
        item5_2.setProduct(product7); // Cam sành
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
        item6_1.setProduct(product1); // Xoài cát Hòa Lộc
        item6_1.setQuantity(3);
        item6_1.setUnitPrice(new BigDecimal("120000"));
        orderItemService.addOderItem(item6_1);

        OrderItemEntity item6_2 = new OrderItemEntity();
        item6_2.setOrder(order6);
        item6_2.setProduct(product5); // Táo Envy Mỹ
        item6_2.setQuantity(1);
        item6_2.setUnitPrice(new BigDecimal("150000"));
        orderItemService.addOderItem(item6_2);

        OrderItemEntity item6_3 = new OrderItemEntity();
        item6_3.setOrder(order6);
        item6_3.setProduct(product7); // Cam sành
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
        item7_1.setProduct(product3); // Măng cụt Bến Tre
        item7_1.setQuantity(3);
        item7_1.setUnitPrice(new BigDecimal("85000"));
        orderItemService.addOderItem(item7_1);

        OrderItemEntity item7_2 = new OrderItemEntity();
        item7_2.setOrder(order7);
        item7_2.setProduct(product4); // Chôm chôm Nhãn
        item7_2.setQuantity(2);
        item7_2.setUnitPrice(new BigDecimal("70000"));
        orderItemService.addOderItem(item7_2);

        // ========== TẠO CARTS & CART ITEMS ==========

        // Cart cho user3
        CartEntity cart1 = new CartEntity();
        cart1.setUserId(user3.getUserID());
        cartService.addCart(cart1);

        CartItemEntity cartItem1 = new CartItemEntity();
        cartItem1.setCart(cart1);
        cartItem1.setProduct(product1); // Xoài cát Hòa Lộc
        cartItem1.setQuantity(2);
        cartItem1.setUnitPrice(new BigDecimal("120000"));
        cartItemService.addCartItem(cartItem1);

        CartItemEntity cartItem2 = new CartItemEntity();
        cartItem2.setCart(cart1);
        cartItem2.setProduct(product6); // Nho xanh không hạt
        cartItem2.setQuantity(1);
        cartItem2.setUnitPrice(new BigDecimal("180000"));
        cartItemService.addCartItem(cartItem2);

        // ========== TẠO REVIEWS ==========

        ReviewEntity review1 = new ReviewEntity();
        review1.setUser(user3);
        review1.setProduct(product1); // Xoài cát Hòa Lộc
        review1.setRating(5);
        review1.setComment("Xoài rất ngon và ngọt, sẽ mua lại!");
        review1.setCreatedAt(java.time.LocalDate.now());
        reviewService.addReview(review1);

        ReviewEntity review2 = new ReviewEntity();
        review2.setUser(user4);
        review2.setProduct(product3); // Măng cụt Bến Tre
        review2.setRating(4);
        review2.setComment("Măng cụt tươi, múi to nhưng có vài trái bị sâu");
        review2.setCreatedAt(java.time.LocalDate.now().minusDays(2));
        reviewService.addReview(review2);
    }
}
