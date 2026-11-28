package com.nyrissa.wholesale_portal.service;

import com.nyrissa.wholesale_portal.entity.Product;
import com.nyrissa.wholesale_portal.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;


    private final String UPLOAD_DIR = "uploads/";

    // 1. Add New Product with Image
    public Product addProduct(String name, String category, String description,
                              Double wholesalePrice, boolean showPrice, MultipartFile imageFile) throws IOException {


        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }


        String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);


        Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);


        Product product = new Product();
        product.setName(name);
        product.setCategory(category);
        product.setDescription(description);
        product.setWholesalePrice(wholesalePrice);
        product.setShowPrice(showPrice);
        product.setImageUrl("/uploads/" + fileName);

        return productRepository.save(product);
    }

    // 2. Get All Products (Catalogue ke liye)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }


    public Product togglePriceVisibility(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found!"));
        product.setShowPrice(!product.isShowPrice());
        return productRepository.save(product);
    }

    // 4. Delete Product
    public void deleteProduct(Long productId) {
        productRepository.deleteById(productId);
    }
}
