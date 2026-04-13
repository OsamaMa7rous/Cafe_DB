package com.example.CafeSystem.Service;

import com.example.CafeSystem.Entities.Product;
import com.example.CafeSystem.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    public List<Product> getProducts() {
        return productRepo.findAll();
    }
    public Product getProduct(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));    }

    public Product addProduct(Product product) {
        return productRepo.save(product);

    }

    public String deleteProduct(Long id) {
        if (!productRepo.existsById(id)) {
            throw new RuntimeException("Product not found");
        }
        productRepo.deleteById(id);
        return "Product deleted successfully";

    }

    public Product updateProduct(Long id ,Product newProduct) {
        Product product = getProduct(id);
        if(product!=null){
            product.setName(newProduct.getName());
            product.setPrice(newProduct.getPrice());
            product.setCategory(newProduct.getCategory());
           return productRepo.save(product);

        }else throw new RuntimeException("Product not found");

    }
}
