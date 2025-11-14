package ass.webfruithsf302.controller;

import ass.webfruithsf302.entity.OrderEntity;
import ass.webfruithsf302.service.OrderService;
import ass.webfruithsf302.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OrderController {
    @Autowired private OrderService orderService;
    @Autowired private ProductService productService;

    @PostMapping("/{role}/orders/update-status/{id}")
    public String updateOrderStatus(
            @PathVariable String role,
            @PathVariable("id") Long orderId,
            @RequestParam("status") String newStatus) {

        orderService.updateStatus(orderId, newStatus);
        return "redirect:/" + role + "/orders";
    }

    @GetMapping("/{role}/orders/detail/{id}")
    public String orderDetail(
            @PathVariable String role,
            @PathVariable("id") Long orderId,
            Model model) {

        OrderEntity order = orderService.getOrderById(orderId);
        model.addAttribute("currentNavbar", "orders");
        model.addAttribute("order", order);
        model.addAttribute("role", role);

        // Nếu muốn thêm danh sách sản phẩm có thể thêm vào select dropdown
        model.addAttribute("allProducts", productService.getAllProducts(Pageable.unpaged()));

        return "management/order-detail";
    }

    // Thêm sản phẩm vào đơn hàng
    @PostMapping("/{role}/orders/detail/{id}/add-item")
    public String addOrderItem(
            @PathVariable String role,
            @PathVariable("id") Long orderId,
            @RequestParam Long productId,
            @RequestParam int quantity) {

        orderService.addProductToOrder(orderId, productId, quantity);
        return "redirect:/" + role + "/orders/detail/" + orderId;
    }



    @PostMapping("/{role}/orders/detail/{id}/remove-item")
    public String removeOrderItem(
            @PathVariable String role,
            @PathVariable("id") Long orderId,
            @RequestParam Long orderItemId) {

        orderService.removeProductFromOrder(orderItemId);
        return "redirect:/" + role + "/orders/detail/" + orderId;
    }

}
