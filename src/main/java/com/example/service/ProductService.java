package com.example.service;

import com.example.dao.ProductDAO;
import com.example.dto.ProductDTO;
import com.example.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service layer for Product operations.
 * Converts between Product model and ProductDTO.
 */
@Service
public class ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    private final ProductDAO productDAO;

    public ProductService(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    public Product saveProduct(Product product) {
        ProductDTO dto = toDTO(product);
        ProductDTO saved = productDAO.save(dto);
        return toModel(saved);
    }

    public List<Product> getAllProducts() {
        List<ProductDTO> dtos = productDAO.findAll();
        List<Product> products = new ArrayList<>();
        for (ProductDTO dto : dtos) {
            products.add(toModel(dto));
        }
        return products;
    }

    public Product getProductById(Long id) {
        ProductDTO dto = productDAO.findById(id);
        return dto == null ? null : toModel(dto);
    }

    public Product updateProduct(Long id, Product product) {
        ProductDTO dto = toDTO(product);
        ProductDTO updated = productDAO.update(id, dto);
        return updated == null ? null : toModel(updated);
    }

    public boolean deleteProduct(Long id) {
        return productDAO.delete(id);
    }

    private ProductDTO toDTO(Product p) {
        return new ProductDTO(p.getName(), p.getTitle(), p.getPrice(), p.getImageUrl(), p.getNotes());
    }

    private Product toModel(ProductDTO dto) {
        Product p = new Product(dto.getName(), dto.getTitle(), dto.getPrice(), dto.getImageUrl(), dto.getNotes());
        p.setId(dto.getId());
        return p;
    }
}