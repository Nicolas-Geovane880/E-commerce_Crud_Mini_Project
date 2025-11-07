package E_Commerce.EcommerceTest.controller;

import E_Commerce.EcommerceTest.entity.Product;
import E_Commerce.EcommerceTest.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping (path = "products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<Product> save (@RequestBody Product product) {
        Product savedProduct = productService.save(product);

        return ResponseEntity.ok(savedProduct);
    }

    @GetMapping (path = "/all")
    public ResponseEntity<List<Product>> listAll () {
        List<Product> allProducts = productService.listAll();

        return ResponseEntity.ok(allProducts);
    }
}
