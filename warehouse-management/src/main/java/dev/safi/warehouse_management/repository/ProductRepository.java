package dev.safi.warehouse_management.repository;

import dev.safi.warehouse_management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
