package com.example.controller;

import com.example.model.Product;
import com.example.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Handles product management pages and REST API.
 *
 * Images are saved to: ./data/uploads/ (same folder as the H2 database)
 * and served via the /uploads/** mapping in dispatcher-servlet.xml.
 */
@Controller
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    // Upload directory — same place as H2 database files for simplicity
    private static final String UPLOAD_DIR = "./data/uploads";

    private static final Pattern URL_PATTERN =
            Pattern.compile("^(https?://)[\\w.-]+\\.[a-zA-Z]{2,}.*$");

    @Autowired
    private ProductService productService;

    // -------------------------------------------------------------------------
    // UI pages
    // -------------------------------------------------------------------------

    @GetMapping("/products")
    public String showProductList(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "productList";
    }

    @GetMapping("/products/new")
    public String showProductForm() {
        return "productForm";
    }

    @GetMapping("/products/summary")
    public String showProductSummary(
            @RequestParam("name")                          String name,
            @RequestParam("title")                         String title,
            @RequestParam("price")                         String price,
            @RequestParam(value = "imageUrl", required = false) String imageUrl,
            @RequestParam(value = "notes",    required = false) String notes,
            Model model) {
        model.addAttribute("name",     name);
        model.addAttribute("title",    title);
        model.addAttribute("price",    price);
        model.addAttribute("imageUrl", imageUrl != null ? imageUrl : "");
        model.addAttribute("notes",    notes    != null ? notes    : "");
        return "productSummary";
    }

    // -------------------------------------------------------------------------
    // REST API — multipart (file upload)
    // -------------------------------------------------------------------------

    @PostMapping(value = "/api/products", consumes = "multipart/form-data")
    @ResponseBody
    public ResponseEntity<?> createProductMultipart(
            @RequestParam("name")                               String name,
            @RequestParam("title")                              String title,
            @RequestParam("price")                              String priceStr,
            @RequestParam(value = "notes",     required = false) String notes,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            HttpServletRequest request) {

        try {
            Map<String, String> errors = new HashMap<>();

            if (name == null || name.trim().isEmpty())
                errors.put("name", "Product name is required");
            if (title == null || title.trim().isEmpty())
                errors.put("title", "Product title is required");

            double price = 0;
            try {
                price = Double.parseDouble(priceStr);
                if (price <= 0) errors.put("price", "Price must be greater than 0");
            } catch (NumberFormatException e) {
                errors.put("price", "Price must be a valid number");
            }

            if (!errors.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("status", "error");
                response.put("errors", errors);
                return ResponseEntity.badRequest().body(response);
            }

            // Save uploaded image
            String imageUrl = "";
            if (imageFile != null && !imageFile.isEmpty()) {
                imageUrl = saveImage(imageFile, request);
            }

            Product product = new Product(
                    name.trim(), title.trim(), price,
                    imageUrl, notes == null ? "" : notes.trim());
            Product saved = productService.saveProduct(product);
            logger.info("Product created: {} id={}", saved.getName(), saved.getId());

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("product", saved);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error creating product: {}", e.getMessage(), e);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", "Unexpected error occurred: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // -------------------------------------------------------------------------
    // REST API — JSON body (URL-based image)
    // -------------------------------------------------------------------------

    @PostMapping(value = "/api/products", consumes = "application/json")
    @ResponseBody
    public ResponseEntity<?> createProductJson(@RequestBody Product product) {
        try {
            Map<String, String> errors = new HashMap<>();

            if (product.getName() == null || product.getName().trim().isEmpty())
                errors.put("name", "Product name is required");
            if (product.getTitle() == null || product.getTitle().trim().isEmpty())
                errors.put("title", "Product title is required");
            if (product.getPrice() <= 0)
                errors.put("price", "Price must be greater than 0");
            if (product.getImageUrl() != null && !product.getImageUrl().trim().isEmpty()
                    && !URL_PATTERN.matcher(product.getImageUrl().trim()).matches())
                errors.put("imageUrl", "Image URL is not valid");

            if (!errors.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("status", "error");
                response.put("errors", errors);
                return ResponseEntity.badRequest().body(response);
            }

            Product saved = productService.saveProduct(product);
            logger.info("Product created via JSON: {} id={}", saved.getName(), saved.getId());

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("product", saved);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error creating product: {}", e.getMessage(), e);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", "Unexpected error occurred");
            return ResponseEntity.status(500).body(response);
        }
    }

    // -------------------------------------------------------------------------
    // REST API — list and delete
    // -------------------------------------------------------------------------

    @GetMapping("/api/products")
    @ResponseBody
    public ResponseEntity<?> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("products", products);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/api/products/{id}")
    @ResponseBody
    public ResponseEntity<?> deleteProduct(@PathVariable("id") Long id) {
        try {
            boolean deleted = productService.deleteProduct(id);
            if (!deleted) {
                Map<String, Object> response = new HashMap<>();
                response.put("status", "error");
                response.put("message", "Product not found");
                return ResponseEntity.status(404).body(response);
            }
            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Product deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error deleting product {}: {}", id, e.getMessage(), e);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", "Unexpected error occurred");
            return ResponseEntity.status(500).body(response);
        }
    }

    // -------------------------------------------------------------------------
    // Helper — save uploaded image to ./data/uploads/
    // -------------------------------------------------------------------------

    private String saveImage(MultipartFile file, HttpServletRequest request) throws IOException {
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) dir.mkdirs();

        String originalName = file.getOriginalFilename();
        String extension = "";
        if (originalName != null && originalName.contains(".")) {
            extension = originalName.substring(originalName.lastIndexOf("."));
        }
        String filename = UUID.randomUUID() + extension;

        Path destination = Paths.get(UPLOAD_DIR, filename);
        Files.write(destination, file.getBytes());
        logger.info("Image saved to: {}", destination.toAbsolutePath());

        // Return URL path for browser
        return request.getContextPath() + "/uploads/" + filename;
    }
}