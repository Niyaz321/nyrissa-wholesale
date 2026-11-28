package com.nyrissa.wholesale_portal.controller;

import com.nyrissa.wholesale_portal.entity.Product;
import com.nyrissa.wholesale_portal.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductService productService;

    // 1. Add Product (Admin)
    @PostMapping("/add")
    public ResponseEntity<?> addProduct(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "wholesalePrice", required = false) Double wholesalePrice,
            @RequestParam(value = "showPrice", defaultValue = "false") boolean showPrice,
            @RequestParam("image") MultipartFile image) {
        try {
            Product savedProduct = productService.addProduct(name, category, description, wholesalePrice, showPrice, image);
            return ResponseEntity.ok(savedProduct);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error uploading product: " + e.getMessage());
        }
    }

    // 2. Get All Products (Customer & Admin)
    @GetMapping("/all")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // 3. Toggle Price Visibility (Admin)
    @PutMapping("/{id}/toggle-price")
    public ResponseEntity<?> togglePrice(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(productService.togglePriceVisibility(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 4. Delete Product (Admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully!");
    }
}
