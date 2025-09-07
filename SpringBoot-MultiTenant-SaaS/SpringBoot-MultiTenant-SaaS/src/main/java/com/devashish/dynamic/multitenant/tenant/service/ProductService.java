package com.devashish.dynamic.multitenant.tenant.service;

import com.devashish.dynamic.multitenant.tenant.entity.Product;

import java.util.List;

/**
 * @author    devashish   
 */
public interface ProductService {

    List<Product> getAllProduct();
}
