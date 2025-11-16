package com.sanaz.assignments.api;

import com.sanaz.assignments.model.Order;
import com.sanaz.assignments.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("orders")
@RequiredArgsConstructor
public class OrderApi {

    private final OrderService orderService;

    @GetMapping("/{sellerId}/{orderId}")
    public Order getOrder(@PathVariable("sellerId") long sellerId,
                          @PathVariable("orderId") long orderId) {

        return orderService.find(orderId, sellerId);
    }

    @PostMapping("/{sellerId}")
    public Order addOrUpdateOrder(@RequestBody Order order,
                                  @PathVariable("sellerId") long sellerId) {

        return orderService.save(order, sellerId);
    }
}
