package com.devashish.dynamic.multitenant.tenant.service;

import com.devashish.dynamic.multitenant.tenant.entity.Product;
import com.devashish.dynamic.multitenant.tenant.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author    devashish   
 */
@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository productRepository;

    @Override
    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }
}
