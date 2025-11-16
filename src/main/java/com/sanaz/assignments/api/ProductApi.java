package com.sanaz.assignments.api;


import com.sanaz.assignments.model.Product;
import com.sanaz.assignments.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("products")
@RequiredArgsConstructor
public class ProductApi {

    private final ProductService productService;

    @PostMapping("/{sellerId}")
    public Product updateProduct(@RequestBody Product product,
                               @PathVariable("sellerId") Long sellerId) {

        return productService.save(product, sellerId);
    }

    @GetMapping("/{sellerId}/{productId}")
    public Product getProduct(@PathVariable("productId") long productId,
                               @PathVariable("sellerId") Long sellerId) {

        return productService.find(productId, sellerId);
    }
}
