package com.rodrigoguzman.tt_variety_store.service;

import java.util.List;

import com.rodrigoguzman.tt_variety_store.dto.ProductDTO;
import com.rodrigoguzman.tt_variety_store.model.Product;

public interface IProductService {
    ProductDTO createProduct(Product product);

    List<ProductDTO> getAllProducts();

    ProductDTO getProductById(Long id);

    ProductDTO updateProduct(Long id, Product product);

    void deleteProduct(Long id);

    List<ProductDTO> getProductsLackOfStock();
}
