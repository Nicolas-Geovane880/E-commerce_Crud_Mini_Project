package E_Commerce.EcommerceTest.service;

import E_Commerce.EcommerceTest.dto.OrderPostRequest;
import E_Commerce.EcommerceTest.dto.OrderProductPostRequest;
import E_Commerce.EcommerceTest.entity.Product;
import E_Commerce.EcommerceTest.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Map<Product, Integer> getProductsAndTheirQuantities (OrderPostRequest request) {
        Map<Long, Integer>  items = request.items().stream()
                .collect(Collectors.toMap(OrderProductPostRequest::productId,
                         OrderProductPostRequest::quantity,
                         Integer::sum));

        List<Product> allProducts = findAllById(items.keySet());

        return allProducts.stream()
                .collect(Collectors.toMap(p -> p,
                                          p -> items.get(p.getId())));
    }

    public Product save (Product product) {
        return productRepository.save(product);
    }

    public List<Product> listAll () {
        return productRepository.findAll();
    }

    public Product findById (Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product not found!"));
    }

    public List<Product> findAllById (Iterable<Long> allIds) {
        return productRepository.findAllById(allIds);
    }


}
