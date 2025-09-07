package com.devashish.dynamic.multitenant.tenant.repository;

import com.devashish.dynamic.multitenant.tenant.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author    devashish   
 */
public interface ProductRepository extends JpaRepository<Product, Integer> {
}
