package com.example.dao;

import com.example.dto.ProductDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

/**
 * JDBC implementation of ProductDAO.
 * Uses same H2 database as EmployeeDAOImpl.
 */
@Repository
public class ProductDAOImpl implements ProductDAO {

    private static final Logger logger = LoggerFactory.getLogger(ProductDAOImpl.class);

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<ProductDTO> rowMapper = (rs, rowNum) -> new ProductDTO(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("title"),
            rs.getDouble("price"),
            rs.getString("image_url"),
            rs.getString("notes"));

    public ProductDAOImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        initTable();
    }

    private void initTable() {
        try {
            jdbcTemplate.execute(
                    "CREATE TABLE IF NOT EXISTS products (" +
                            "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                            "name VARCHAR(255) NOT NULL, " +
                            "title VARCHAR(255) NOT NULL, " +
                            "price DOUBLE NOT NULL, " +
                            "image_url VARCHAR(500), " +
                            "notes VARCHAR(1000)" +
                            ")");
            logger.info("Products table initialized successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize products table: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public ProductDTO save(ProductDTO product) {
        String sql = "INSERT INTO products (name, title, price, image_url, notes) VALUES (?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[] { "id" });
            ps.setString(1, product.getName());
            ps.setString(2, product.getTitle());
            ps.setDouble(3, product.getPrice());
            ps.setString(4, product.getImageUrl());
            ps.setString(5, product.getNotes());
            return ps;
        }, keyHolder);

        Long generatedId = keyHolder.getKey().longValue();
        product.setId(generatedId);

        return product;
    }

    @Override
    public List<ProductDTO> findAll() {
        try {
            return jdbcTemplate.query("SELECT * FROM products", rowMapper);
        } catch (Exception e) {
            logger.error("Error fetching all products: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public ProductDTO findById(Long id) {
        try {
            List<ProductDTO> results = jdbcTemplate.query(
                    "SELECT * FROM products WHERE id = ?", rowMapper, id);
            return results.isEmpty() ? null : results.get(0);
        } catch (Exception e) {
            logger.error("Error fetching product with id {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public ProductDTO update(Long id, ProductDTO product) {
        try {
            int rows = jdbcTemplate.update(
                    "UPDATE products SET name = ?, title = ?, price = ?, image_url = ?, notes = ? WHERE id = ?",
                    product.getName(),
                    product.getTitle(),
                    product.getPrice(),
                    product.getImageUrl(),
                    product.getNotes(),
                    id);
            if (rows == 0)
                return null;
            product.setId(id);
            logger.info("Product updated with id: {}", id);
            return product;
        } catch (Exception e) {
            logger.error("Error updating product with id {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            int rows = jdbcTemplate.update("DELETE FROM products WHERE id = ?", id);
            if (rows > 0) {
                logger.info("Product deleted with id: {}", id);
                return true;
            }
            return false;
        } catch (Exception e) {
            logger.error("Error deleting product with id {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }
}