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
        user1.setFullName("Master Admin");
        user1.setEmail("admin@fruitstore.com");
        user1.setPassword("admin123");
        user1.setPhone("0901234567");
        user1.setAddress("123 Nguyễn Huệ, Quận 1, TP.HCM");
        user1.setRole(role1);
        userService.addUser(user1);


        // ========== THÊM 4 ADMIN ==========

// Admin 1
        UserEntity admin1 = new UserEntity();
        admin1.setFullName("Nguyễn Văn Quản Trị");
        admin1.setEmail("admin1@fruitstore.com");
        admin1.setPassword("admin123");
        admin1.setPhone("0901111111");
        admin1.setAddress("123 Lê Duẩn, Quận 1, TP.HCM");
        admin1.setRole(role1);
        userService.addUser(admin1);

// Admin 2
        UserEntity admin2 = new UserEntity();
        admin2.setFullName("Trần Thị Quản Lý");
        admin2.setEmail("admin2@fruitstore.com");
        admin2.setPassword("admin123");
        admin2.setPhone("0902222222");
        admin2.setAddress("456 Pasteur, Quận 3, TP.HCM");
        admin2.setRole(role1);
        userService.addUser(admin2);

// Admin 3
        UserEntity admin3 = new UserEntity();
        admin3.setFullName("Lê Hoàng Admin");
        admin3.setEmail("admin3@fruitstore.com");
        admin3.setPassword("admin123");
        admin3.setPhone("0903333333");
        admin3.setAddress("789 Nguyễn Huệ, Quận 1, TP.HCM");
        admin3.setRole(role1);
        userService.addUser(admin3);

// Admin 4
        UserEntity admin4 = new UserEntity();
        admin4.setFullName("Phạm Minh Administrator");
        admin4.setEmail("admin4@fruitstore.com");
        admin4.setPassword("admin123");
        admin4.setPhone("0904444444");
        admin4.setAddress("321 Lý Tự Trọng, Quận 1, TP.HCM");
        admin4.setRole(role1);
        userService.addUser(admin4);

// ========== THÊM 4 STAFF ==========

        // Staff
        UserEntity user2 = new UserEntity();
        user2.setFullName("Trần Thị Thu");
        user2.setEmail("staff@fruitstore.com");
        user2.setPassword("staff123");
        user2.setPhone("0902345678");
        user2.setAddress("456 Lê Lợi, Quận 3, TP.HCM");
        user2.setRole(role2);
        userService.addUser(user2);

// Staff 1
        UserEntity staff1 = new UserEntity();
        staff1.setFullName("Hoàng Văn Nhân Viên");
        staff1.setEmail("staff1@fruitstore.com");
        staff1.setPassword("staff123");
        staff1.setPhone("0905555555");
        staff1.setAddress("111 Võ Văn Tần, Quận 3, TP.HCM");
        staff1.setRole(role2);
        userService.addUser(staff1);

// Staff 2
        UserEntity staff2 = new UserEntity();
        staff2.setFullName("Đặng Thị Thu Ngân");
        staff2.setEmail("staff2@fruitstore.com");
        staff2.setPassword("staff123");
        staff2.setPhone("0906666666");
        staff2.setAddress("222 Hai Bà Trưng, Quận 1, TP.HCM");
        staff2.setRole(role2);
        userService.addUser(staff2);

// Staff 3
        UserEntity staff3 = new UserEntity();
        staff3.setFullName("Vũ Minh Nhật");
        staff3.setEmail("staff3@fruitstore.com");
        staff3.setPassword("staff123");
        staff3.setPhone("0907777777");
        staff3.setAddress("333 Lê Lợi, Quận 1, TP.HCM");
        staff3.setRole(role2);
        userService.addUser(staff3);

// Staff 4
        UserEntity staff4 = new UserEntity();
        staff4.setFullName("Ngô Thị Kim Chi");
        staff4.setEmail("staff4@fruitstore.com");
        staff4.setPassword("staff123");
        staff4.setPhone("0908888888");
        staff4.setAddress("444 Trần Hưng Đạo, Quận 5, TP.HCM");
        staff4.setRole(role2);
        userService.addUser(staff4);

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

        // ========== THÊM 20 USERS MỚI ==========

// Customer 5
        UserEntity user7 = new UserEntity();
        user7.setFullName("Vũ Thanh Hà");
        user7.setEmail("ha.vu@gmail.com");
        user7.setPassword("ha123");
        user7.setPhone("0907890123");
        user7.setAddress("222 Nguyễn Trãi, Quận 5, TP.HCM");
        user7.setRole(role3);
        userService.addUser(user7);

// Customer 6
        UserEntity user8 = new UserEntity();
        user8.setFullName("Ngô Quang Minh");
        user8.setEmail("minh.ngo@gmail.com");
        user8.setPassword("minh123");
        user8.setPhone("0908901234");
        user8.setAddress("333 Lý Tự Trọng, Quận 1, TP.HCM");
        user8.setRole(role3);
        userService.addUser(user8);

// Customer 7
        UserEntity user9 = new UserEntity();
        user9.setFullName("Trần Thị Kim Anh");
        user9.setEmail("kimanh.tran@gmail.com");
        user9.setPassword("kimanh123");
        user9.setPhone("0909012345");
        user9.setAddress("444 Cách Mạng Tháng 8, Quận 10, TP.HCM");
        user9.setRole(role3);
        userService.addUser(user9);

// Customer 8
        UserEntity user10 = new UserEntity();
        user10.setFullName("Lý Văn Hùng");
        user10.setEmail("hung.ly@gmail.com");
        user10.setPassword("hung123");
        user10.setPhone("0910123456");
        user10.setAddress("555 Phạm Ngũ Lão, Quận Gò Vấp, TP.HCM");
        user10.setRole(role3);
        userService.addUser(user10);

// Customer 9
        UserEntity user11 = new UserEntity();
        user11.setFullName("Đỗ Thị Thuỷ");
        user11.setEmail("thuy.do@gmail.com");
        user11.setPassword("thuy123");
        user11.setPhone("0911234567");
        user11.setAddress("666 Lê Văn Sỹ, Quận Phú Nhuận, TP.HCM");
        user11.setRole(role3);
        userService.addUser(user11);

// Customer 10
        UserEntity user12 = new UserEntity();
        user12.setFullName("Phan Văn Đạt");
        user12.setEmail("dat.phan@gmail.com");
        user12.setPassword("dat123");
        user12.setPhone("0912345678");
        user12.setAddress("777 Nguyễn Văn Linh, Quận 7, TP.HCM");
        user12.setRole(role3);
        userService.addUser(user12);

// Customer 11
        UserEntity user13 = new UserEntity();
        user13.setFullName("Bùi Thị Ngọc");
        user13.setEmail("ngoc.bui@gmail.com");
        user13.setPassword("ngoc123");
        user13.setPhone("0913456789");
        user13.setAddress("888 Hoàng Văn Thụ, Quận Tân Bình, TP.HCM");
        user13.setRole(role3);
        userService.addUser(user13);

// Customer 12
        UserEntity user14 = new UserEntity();
        user14.setFullName("Hồ Quốc Bảo");
        user14.setEmail("bao.ho@gmail.com");
        user14.setPassword("bao123");
        user14.setPhone("0914567890");
        user14.setAddress("999 Võ Văn Ngân, Quận Thủ Đức, TP.HCM");
        user14.setRole(role3);
        userService.addUser(user14);

// Customer 13
        UserEntity user15 = new UserEntity();
        user15.setFullName("Đinh Thị Hương");
        user15.setEmail("huong.dinh@gmail.com");
        user15.setPassword("huong123");
        user15.setPhone("0915678901");
        user15.setAddress("101 Lê Quang Định, Quận Bình Thạnh, TP.HCM");
        user15.setRole(role3);
        userService.addUser(user15);

// Customer 14
        UserEntity user16 = new UserEntity();
        user16.setFullName("Mai Văn Phong");
        user16.setEmail("phong.mai@gmail.com");
        user16.setPassword("phong123");
        user16.setPhone("0916789012");
        user16.setAddress("121 Nguyễn Thái Học, Quận 1, TP.HCM");
        user16.setRole(role3);
        userService.addUser(user16);

// Customer 15
        UserEntity user17 = new UserEntity();
        user17.setFullName("Cao Thị Lan Anh");
        user17.setEmail("lananh.cao@gmail.com");
        user17.setPassword("lananh123");
        user17.setPhone("0917890123");
        user17.setAddress("131 Trần Quang Khải, Quận 1, TP.HCM");
        user17.setRole(role3);
        userService.addUser(user17);

// Customer 16
        UserEntity user18 = new UserEntity();
        user18.setFullName("Lâm Văn Tài");
        user18.setEmail("tai.lam@gmail.com");
        user18.setPassword("tai123");
        user18.setPhone("0918901234");
        user18.setAddress("141 Bà Hạt, Quận 10, TP.HCM");
        user18.setRole(role3);
        userService.addUser(user18);

// Customer 17
        UserEntity user19 = new UserEntity();
        user19.setFullName("Võ Thị Mỹ Linh");
        user19.setEmail("mylinh.vo@gmail.com");
        user19.setPassword("mylinh123");
        user19.setPhone("0919012345");
        user19.setAddress("151 Lý Chính Thắng, Quận 3, TP.HCM");
        user19.setRole(role3);
        userService.addUser(user19);

// Customer 18
        UserEntity user20 = new UserEntity();
        user20.setFullName("Trương Quang Huy");
        user20.setEmail("huy.truong@gmail.com");
        user20.setPassword("huy123");
        user20.setPhone("0920123456");
        user20.setAddress("161 Nguyễn Du, Quận Bình Thạnh, TP.HCM");
        user20.setRole(role3);
        userService.addUser(user20);

// Customer 19
        UserEntity user21 = new UserEntity();
        user21.setFullName("Nguyễn Thị Cẩm Tú");
        user21.setEmail("camtu.nguyen@gmail.com");
        user21.setPassword("camtu123");
        user21.setPhone("0921234567");
        user21.setAddress("171 Điện Biên Phủ, Quận Bình Thạnh, TP.HCM");
        user21.setRole(role3);
        userService.addUser(user21);

// Customer 20
        UserEntity user22 = new UserEntity();
        user22.setFullName("Phạm Đức Anh");
        user22.setEmail("ducanh.pham@gmail.com");
        user22.setPassword("ducanh123");
        user22.setPhone("0922345678");
        user22.setAddress("181 Xô Viết Nghệ Tĩnh, Quận Bình Thạnh, TP.HCM");
        user22.setRole(role3);
        userService.addUser(user22);

// Customer 21
        UserEntity user23 = new UserEntity();
        user23.setFullName("Lê Thị Bích Ngọc");
        user23.setEmail("bichngoc.le@gmail.com");
        user23.setPassword("bichngoc123");
        user23.setPhone("0923456789");
        user23.setAddress("191 Cao Thắng, Quận 10, TP.HCM");
        user23.setRole(role3);
        userService.addUser(user23);

// Customer 22
        UserEntity user24 = new UserEntity();
        user24.setFullName("Hoàng Văn Thịnh");
        user24.setEmail("thinh.hoang@gmail.com");
        user24.setPassword("thinh123");
        user24.setPhone("0924567890");
        user24.setAddress("201 Lê Hồng Phong, Quận 10, TP.HCM");
        user24.setRole(role3);
        userService.addUser(user24);

// Customer 23
        UserEntity user25 = new UserEntity();
        user25.setFullName("Đặng Minh Khôi");
        user25.setEmail("minhkhoi.dang@gmail.com");
        user25.setPassword("minhkhoi123");
        user25.setPhone("0925678901");
        user25.setAddress("211 Nguyễn Tri Phương, Quận 5, TP.HCM");
        user25.setRole(role3);
        userService.addUser(user25);

// Customer 24
        UserEntity user26 = new UserEntity();
        user26.setFullName("Vương Thị Ánh Tuyết");
        user26.setEmail("anhtuyet.vuong@gmail.com");
        user26.setPassword("anhtuyet123");
        user26.setPhone("0926789012");
        user26.setAddress("221 Trần Phú, Quận 5, TP.HCM");
        user26.setRole(role3);
        userService.addUser(user26);

// Customer 25
        UserEntity user27 = new UserEntity();
        user27.setFullName("Tô Quang Trung");
        user27.setEmail("quangtrung.to@gmail.com");
        user27.setPassword("quangtrung123");
        user27.setPhone("0927890123");
        user27.setAddress("231 Hồng Bàng, Quận 6, TP.HCM");
        user27.setRole(role3);
        userService.addUser(user27);

// Customer 26
        UserEntity user28 = new UserEntity();
        user28.setFullName("Chu Thị Hồng Nhung");
        user28.setEmail("hongnhung.chu@gmail.com");
        user28.setPassword("hongnhung123");
        user28.setPhone("0928901234");
        user28.setAddress("241 An Dương Vương, Quận 5, TP.HCM");
        user28.setRole(role3);
        userService.addUser(user28);

        // ========== TẠO PRODUCTS ==========
        // Product 1
        ProductEntity product1 = new ProductEntity();
        product1.setName("Xoài cát Hòa Lộc");
        product1.setDescription("Xoài cát Hòa Lộc thơm ngon, ngọt thanh");
        product1.setPrice(new BigDecimal("120000"));
        product1.setStock(50);
        product1.setImageURL("https://images.unsplash.com/photo-1601493700631-2b16ec4b4716?w=800");
        product1.setCategory(category1);
        productService.addProduct(product1);

        // Product 2
        ProductEntity product2 = new ProductEntity();
        product2.setName("Sầu riêng Monthong");
        product2.setDescription("Sầu riêng Monthong Thái Lan thơm béo");
        product2.setPrice(new BigDecimal("280000"));
        product2.setStock(30);
        product2.setImageURL("https://sauriengoi.vn/wp-content/uploads/2023/08/AdobeStock-93Q2EVldRH-e1697079899709.jpg");
        product2.setCategory(category2);
        productService.addProduct(product2);

        // Product 3
        ProductEntity product3 = new ProductEntity();
        product3.setName("Măng cụt Bến Tre");
        product3.setDescription("Măng cụt Bến Tre ngọt thanh, múi trắng");
        product3.setPrice(new BigDecimal("85000"));
        product3.setStock(80);
        product3.setImageURL("https://images.unsplash.com/photo-1577234286642-fc512a5f8f11?w=800");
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
        product5.setImageURL("https://images.unsplash.com/photo-1560806887-1e4cd0b6cbd6?w=800");
        product5.setCategory(category2);
        productService.addProduct(product5);

        // Product 6
        ProductEntity product6 = new ProductEntity();
        product6.setName("Nho xanh không hạt");
        product6.setDescription("Nho xanh không hạt Úc giòn ngọt");
        product6.setPrice(new BigDecimal("180000"));
        product6.setStock(35);
        product6.setImageURL("https://shop.annam-gourmet.com/pub/media/catalog/product/cache/ee0af4cad0f3673c5271df64bd520339/i/t/item_F106606_e4cf.jpg");
        product6.setCategory(category2);
        productService.addProduct(product6);

        // Product 7
        ProductEntity product7 = new ProductEntity();
        product7.setName("Cam sành");
        product7.setDescription("Cam sành Hà Giang ngọt mát, nhiều nước");
        product7.setPrice(new BigDecimal("50000"));
        product7.setStock(100);
        product7.setImageURL("https://images.unsplash.com/photo-1582979512210-99b6a53386f9?w=800");
        product7.setCategory(category3);
        productService.addProduct(product7);

        // Product 8
        ProductEntity product8 = new ProductEntity();
        product8.setName("Bưởi da xanh");
        product8.setDescription("Bưởi da xanh Bến Tre ngọt thanh");
        product8.setPrice(new BigDecimal("80000"));
        product8.setStock(45);
        product8.setImageURL("https://images.unsplash.com/photo-1611080626919-7cf5a9dbab5b?w=800");
        product8.setCategory(category1);
        productService.addProduct(product8);

        // Product 9
        ProductEntity product9 = new ProductEntity();
        product9.setName("Ổi không hạt");
        product9.setDescription("Ổi không hạt giòn ngọt, ít hạt");
        product9.setPrice(new BigDecimal("35000"));
        product9.setStock(70);
        product9.setImageURL("https://images.unsplash.com/photo-1536511132770-e5058c7e8c46?w=800");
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

        // ========== THÊM 12 PRODUCTS MỚI ==========

// Product 11 - Thanh long ruột đỏ
        ProductEntity product11 = new ProductEntity();
        product11.setName("Thanh long ruột đỏ");
        product11.setDescription("Thanh long ruột đỏ Bình Thuận ngọt thanh, nhiều dinh dưỡng");
        product11.setPrice(new BigDecimal("45000"));
        product11.setStock(65);
        product11.setImageURL("https://hoangphatfruit.com/vnt_upload/product/10_2022/thanh_long_hoang_phat_fruit.jpg");
        product11.setCategory(category1);
        productService.addProduct(product11);

// Product 12 - Dâu tây Đà Lạt
        ProductEntity product12 = new ProductEntity();
        product12.setName("Dâu tây Đà Lạt");
        product12.setDescription("Dâu tây Đà Lạt tươi ngon, thơm ngọt tự nhiên");
        product12.setPrice(new BigDecimal("120000"));
        product12.setStock(25);
        product12.setImageURL("https://images.unsplash.com/photo-1464965911861-746a04b4bca6?w=800");
        product12.setCategory(category3);
        productService.addProduct(product12);

// Product 13 - Cherry Chile
        ProductEntity product13 = new ProductEntity();
        product13.setName("Cherry Chile");
        product13.setDescription("Cherry Chile đỏ tươi, giòn ngọt, nhập khẩu trực tiếp");
        product13.setPrice(new BigDecimal("350000"));
        product13.setStock(20);
        product13.setImageURL("https://images.unsplash.com/photo-1528821128474-27f963b062bf?w=800");
        product13.setCategory(category2);
        productService.addProduct(product13);

// Product 14 - Vải thiều Thanh Hà
        ProductEntity product14 = new ProductEntity();
        product14.setName("Vải thiều Thanh Hà");
        product14.setDescription("Vải thiều Thanh Hà Hải Dương ngọt lịm, cùi dày");
        product14.setPrice(new BigDecimal("75000"));
        product14.setStock(55);
        product14.setImageURL("https://cdn.tgdd.vn/2021/07/CookProduct/1-1200x676-6.jpg");
        product14.setCategory(category3);
        productService.addProduct(product14);

// Product 15 - Kiwi vàng New Zealand
        ProductEntity product15 = new ProductEntity();
        product15.setName("Kiwi vàng New Zealand");
        product15.setDescription("Kiwi vàng New Zealand ngọt thanh, nhiều vitamin C");
        product15.setPrice(new BigDecimal("95000"));
        product15.setStock(30);
        product15.setImageURL("https://images.unsplash.com/photo-1585059895524-72359e06133a?w=800");
        product15.setCategory(category2);
        productService.addProduct(product15);

// Product 16 - Nhãn lồng Hưng Yên
        ProductEntity product16 = new ProductEntity();
        product16.setName("Nhãn lồng Hưng Yên");
        product16.setDescription("Nhãn lồng Hưng Yên cùi dày, ngọt đậm đà");
        product16.setPrice(new BigDecimal("55000"));
        product16.setStock(80);
        product16.setImageURL("https://thuyanhfruits.com/wp-content/uploads/2020/11/nhan.png");
        product16.setCategory(category3);
        productService.addProduct(product16);

// Product 17 - Lê Hàn Quốc
        ProductEntity product17 = new ProductEntity();
        product17.setName("Lê Hàn Quốc");
        product17.setDescription("Lê Hàn Quốc giòn ngọt, nhiều nước, vỏ mỏng");
        product17.setPrice(new BigDecimal("110000"));
        product17.setStock(40);
        product17.setImageURL("https://product.hstatic.net/200000423303/product/le_han_quoc_e14d213bf38347108e9ee9e418efdf35.jpg");
        product17.setCategory(category2);
        productService.addProduct(product17);

// Product 18 - Dứa (Thơm) Queen
        ProductEntity product18 = new ProductEntity();
        product18.setName("Dứa Queen");
        product18.setDescription("Dứa Queen giòn ngọt, thơm lừng, ít xơ");
        product18.setPrice(new BigDecimal("30000"));
        product18.setStock(75);
        product18.setImageURL("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTtz7t6GGUCLPRXW73_UUxmS3O_0_8ETfUQOg&s");
        product18.setCategory(category1);
        productService.addProduct(product18);

// Product 19 - Mận hậu Sơn La
        ProductEntity product19 = new ProductEntity();
        product19.setName("Mận hậu Sơn La");
        product19.setDescription("Mận hậu Sơn La chua ngọt, giòn tan");
        product19.setPrice(new BigDecimal("65000"));
        product19.setStock(45);
        product19.setImageURL("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSSdK2Zayixhuxsb_drIVUc1GV8FsSmLIbINQ&s");
        product19.setCategory(category3);
        productService.addProduct(product19);

// Product 20 - Việt quất Mỹ
        ProductEntity product20 = new ProductEntity();
        product20.setName("Việt quất Mỹ");
        product20.setDescription("Việt quất Mỹ tươi ngon, giàu chất chống oxy hóa");
        product20.setPrice(new BigDecimal("220000"));
        product20.setStock(15);
        product20.setImageURL("https://images.unsplash.com/photo-1498557850523-fd3d118b962e?w=800");
        product20.setCategory(category2);
        productService.addProduct(product20);

// Product 21 - Chanh dây vàng
        ProductEntity product21 = new ProductEntity();
        product21.setName("Chanh dây vàng");
        product21.setDescription("Chanh dây vàng thơm ngon, vị chua ngọt thanh");
        product21.setPrice(new BigDecimal("40000"));
        product21.setStock(60);
        product21.setImageURL("https://images.unsplash.com/photo-1557844352-761f2565b576?w=800");
        product21.setCategory(category1);
        productService.addProduct(product21);

// Product 22 - Bơ sáp Đắk Lắk
        ProductEntity product22 = new ProductEntity();
        product22.setName("Bơ sáp Đắk Lắk");
        product22.setDescription("Bơ sáp Đắk Lắk dẻo béo, nhiều dinh dưỡng");
        product22.setPrice(new BigDecimal("58000"));
        product22.setStock(35);
        product22.setImageURL("https://images.unsplash.com/photo-1523049673857-eb18f1d7b578?w=800");
        product22.setCategory(category1);
        productService.addProduct(product22);

        // ========== THÊM SẢN PHẨM ĐỂ TEST PAGINATION ==========

        // Thêm vào category1 (Trái cây nhiệt đới) - cần thêm 5 sản phẩm nữa
        ProductEntity product23 = new ProductEntity();
        product23.setName("Mít Thái");
        product23.setDescription("Mít Thái ngọt thơm, cùi dày vàng ươm");
        product23.setPrice(new BigDecimal("35000"));
        product23.setStock(50);
        product23.setImageURL("https://images-handler.kamereo.vn/eyJidWNrZXQiOiJpbWFnZS1oYW5kbGVyLXByb2QiLCJrZXkiOiJzdXBwbGllci82NTQvUFJPRFVDVF9JTUFHRS85OWVmMDcwOC1lNTI1LTQ3MDgtOTA3Ni00NDM5YjIzMmY0ZWUucG5nIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo1MDAsImhlaWdodCI6NTAwLCJmaXQiOiJmaWxsIn19fQ==");
        product23.setCategory(category1);
        productService.addProduct(product23);

        ProductEntity product24 = new ProductEntity();
        product24.setName("Cóc non");
        product24.setDescription("Cóc non giòn ngọt, ăn chua chua dễ chịu");
        product24.setPrice(new BigDecimal("28000"));
        product24.setStock(45);
        product24.setImageURL("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQknTk7LQBnHdQz8TfQc7FsYiG0BUg3VmK4hw&s");
        product24.setCategory(category1);
        productService.addProduct(product24);

        ProductEntity product25 = new ProductEntity();
        product25.setName("Đu đủ đỏ");
        product25.setDescription("Đu đủ đỏ chín mọng, ngọt thanh bổ dưỡng");
        product25.setPrice(new BigDecimal("22000"));
        product25.setStock(60);
        product25.setImageURL("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTEdLNdJG4nRA-_M6qbSdypqRfOi-dhMzF0zA&s");
        product25.setCategory(category1);
        productService.addProduct(product25);

        ProductEntity product26 = new ProductEntity();
        product26.setName("Na dai");
        product26.setDescription("Na dai Đà Lạt thơm ngon, ngọt lịm");
        product26.setPrice(new BigDecimal("48000"));
        product26.setStock(38);
        product26.setImageURL("https://traicaytonyteo.com/uploads/source/uploads/be4764e74deb0814923cae37d32f4289-jpg-720x720q80.jpg");
        product26.setCategory(category1);
        productService.addProduct(product26);

        ProductEntity product27 = new ProductEntity();
        product27.setName("Mãng cầu ta");
        product27.setDescription("Mãng cầu ta ngọt thanh, hương thơm đặc trưng");
        product27.setPrice(new BigDecimal("42000"));
        product27.setStock(32);
        product27.setImageURL("https://images.unsplash.com/photo-1590005354167-6da97870c757?w=800");
        product27.setCategory(category1);
        productService.addProduct(product27);

        // Thêm vào category2 (Trái cây nhập khẩu) - cần thêm 7 sản phẩm
        ProductEntity product28 = new ProductEntity();
        product28.setName("Dưa lưới Nhật");
        product28.setDescription("Dưa lưới Nhật Bản ngọt đậm, thịt cam đẹp");
        product28.setPrice(new BigDecimal("280000"));
        product28.setStock(18);
        product28.setImageURL("https://storage.vinaseed.com.vn/Data/2020/03/09/1-dua-taki-637193652987905059.jpg");
        product28.setCategory(category2);
        productService.addProduct(product28);

        ProductEntity product29 = new ProductEntity();
        product29.setName("Nho đỏ Úc");
        product29.setDescription("Nho đỏ Úc không hạt, giòn ngọt tự nhiên");
        product29.setPrice(new BigDecimal("165000"));
        product29.setStock(28);
        product29.setImageURL("https://traicaytonyteo.com/uploads/source/nho-do-uc-1-min.jpg");
        product29.setCategory(category2);
        productService.addProduct(product29);

        ProductEntity product30 = new ProductEntity();
        product30.setName("Cam Úc");
        product30.setDescription("Cam Úc nhập khẩu nguyên trái, nhiều nước");
        product30.setPrice(new BigDecimal("88000"));
        product30.setStock(42);
        product30.setImageURL("https://images.unsplash.com/photo-1547514701-42782101795e?w=800");
        product30.setCategory(category2);
        productService.addProduct(product30);

        ProductEntity product31 = new ProductEntity();
        product31.setName("Lựu đỏ Mỹ");
        product31.setDescription("Lựu đỏ Mỹ hạt to, ngọt mọng nước");
        product31.setPrice(new BigDecimal("125000"));
        product31.setStock(22);
        product31.setImageURL("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSwP4G_A4EJWjLI5troUtmWKFqFr7SRqY5HZQ&s");
        product31.setCategory(category2);
        productService.addProduct(product31);

        ProductEntity product32 = new ProductEntity();
        product32.setName("Bơ Hass Peru");
        product32.setDescription("Bơ Hass Peru béo ngậy, thịt vàng mịn");
        product32.setPrice(new BigDecimal("78000"));
        product32.setStock(35);
        product32.setImageURL("https://images.unsplash.com/photo-1590301157890-4810ed352733?w=800");
        product32.setCategory(category2);
        productService.addProduct(product32);

        ProductEntity product33 = new ProductEntity();
        product33.setName("Táo Fuji Nhật");
        product33.setDescription("Táo Fuji Nhật Bản giòn ngọt, màu đỏ tươi");
        product33.setPrice(new BigDecimal("135000"));
        product33.setStock(30);
        product33.setImageURL("https://upload.wikimedia.org/wikipedia/commons/2/22/Fuji_20101209.jpg");
        product33.setCategory(category2);
        productService.addProduct(product33);

        ProductEntity product34 = new ProductEntity();
        product34.setName("Dâu Hàn Quốc");
        product34.setDescription("Dâu tây Hàn Quốc to, đỏ tươi thơm ngon");
        product34.setPrice(new BigDecimal("185000"));
        product34.setStock(20);
        product34.setImageURL("https://images.unsplash.com/photo-1518635017498-87f514b751ba?w=800");
        product34.setCategory(category2);
        productService.addProduct(product34);

        // Thêm vào category3 (Trái cây theo mùa) - cần thêm 8 sản phẩm
        ProductEntity product35 = new ProductEntity();
        product35.setName("Hồng giòn Đà Lạt");
        product35.setDescription("Hồng giòn Đà Lạt ngọt thanh, giòn tan");
        product35.setPrice(new BigDecimal("65000"));
        product35.setStock(48);
        product35.setImageURL("https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?w=800");
        product35.setCategory(category3);
        productService.addProduct(product35);

        ProductEntity product36 = new ProductEntity();
        product36.setName("Mơ Mộc Châu");
        product36.setDescription("Mơ Mộc Châu chua ngọt đặc trưng vùng cao");
        product36.setPrice(new BigDecimal("72000"));
        product36.setStock(35);
        product36.setImageURL("https://mocchaufood.vn/wp-content/uploads/2018/07/mo-moc-chau3.jpg");
        product36.setCategory(category3);
        productService.addProduct(product36);

        ProductEntity product37 = new ProductEntity();
        product37.setName("Dứa Cầu Đất");
        product37.setDescription("Dứa Cầu Đất Phú Yên thơm ngon đặc sản");
        product37.setPrice(new BigDecimal("38000"));
        product37.setStock(55);
        product37.setImageURL("https://images.unsplash.com/photo-1589820296156-2454bb8a6ad1?w=800");
        product37.setCategory(category3);
        productService.addProduct(product37);

        ProductEntity product38 = new ProductEntity();
        product38.setName("Bưởi năm roi");
        product38.setDescription("Bưởi năm roi Tiền Giang ngọt thanh đặc biệt");
        product38.setPrice(new BigDecimal("52000"));
        product38.setStock(42);
        product38.setImageURL("https://imgcdn.tapchicongthuong.vn/thumb/w_1920/tcct-media/22/11/16/buoi-nam-roi-vuong-thuy-farm-1024x576.jpg");
        product38.setCategory(category3);
        productService.addProduct(product38);

        ProductEntity product39 = new ProductEntity();
        product39.setName("Sung Mỹ");
        product39.setDescription("Sung Mỹ tươi ngon, ngọt thanh bổ dưỡng");
        product39.setPrice(new BigDecimal("68000"));
        product39.setStock(25);
        product39.setImageURL("https://images.unsplash.com/photo-1622205313162-be1d5712a43f?w=800");
        product39.setCategory(category3);
        productService.addProduct(product39);

        ProductEntity product40 = new ProductEntity();
        product40.setName("Quýt đường Hải Hậu");
        product40.setDescription("Quýt đường Hải Hậu Nam Định ngọt lịm");
        product40.setPrice(new BigDecimal("45000"));
        product40.setStock(60);
        product40.setImageURL("https://images.unsplash.com/photo-1580052614034-c55d20bfee3b?w=800");
        product40.setCategory(category3);
        productService.addProduct(product40);

        ProductEntity product41 = new ProductEntity();
        product41.setName("Khóm Cần Thơ");
        product41.setDescription("Khóm Cần Thơ thơm ngọt đặc sản miền Tây");
        product41.setPrice(new BigDecimal("32000"));
        product41.setStock(52);
        product41.setImageURL("https://i.ytimg.com/vi/oxomEwFv36w/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLCJ_t28RAh88wugSs0glD5XOpUo7w");
        product41.setCategory(category3);
        productService.addProduct(product41);

        ProductEntity product42 = new ProductEntity();
        product42.setName("Hồng xiêm");
        product42.setDescription("Hồng xiêm Đà Lạt mềm ngọt, ăn ngon");
        product42.setPrice(new BigDecimal("58000"));
        product42.setStock(38);
        product42.setImageURL("https://www.vinmec.com/static/uploads/20210616_091534_636034_hong_xiem_max_1800x1800_jpg_da211e41dc.jpg");
        product42.setCategory(category3);
        productService.addProduct(product42);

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
        reviewService.saveReview(review1);

        ReviewEntity review2 = new ReviewEntity();
        review2.setUser(user4);
        review2.setProduct(product3); // Măng cụt Bến Tre
        review2.setRating(4);
        review2.setComment("Măng cụt tươi, múi to nhưng có vài trái bị sâu");
        review2.setCreatedAt(java.time.LocalDate.now().minusDays(2));
        reviewService.saveReview(review2);
    }
}
