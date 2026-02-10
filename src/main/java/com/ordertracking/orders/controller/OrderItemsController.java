    package com.ordertracking.orders.controller;

    import java.util.List;

    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RequestParam;
    import org.springframework.web.bind.annotation.RestController;

    import com.ordertracking.orders.dto.OrderItemDTO;
    import com.ordertracking.orders.dto.OrderItemsProductDTO;
    import com.ordertracking.orders.service.OrderItemsService;

    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;


    @RestController
    @RequestMapping("/api/orders")
    public class OrderItemsController {
        
        @Autowired
        private OrderItemsService orderItemsService;

        @GetMapping("/{ordId}/items")
        public List<OrderItemDTO> getMethodName(@PathVariable Long ordId) {
            return orderItemsService.getOrderItemsByOrderId(ordId);
        }
        @GetMapping("/by-product")
        public List<OrderItemsProductDTO> getOrderItemsByProduct(
                @RequestParam String productName) {

            return orderItemsService.getOrderItemsByProductName(productName);
        }    

        
    }
