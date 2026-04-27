package com.example.dao;

import com.example.dto.ProductDTO;
import java.util.List;

/**
 * DAO interface for Product database operations.
 */
public interface ProductDAO {
    ProductDTO save(ProductDTO product);
    List<ProductDTO> findAll();
    ProductDTO findById(Long id);
    ProductDTO update(Long id, ProductDTO product);
    boolean delete(Long id);
}