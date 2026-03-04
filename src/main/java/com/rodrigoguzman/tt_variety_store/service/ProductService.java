package com.rodrigoguzman.tt_variety_store.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rodrigoguzman.tt_variety_store.dto.ProductDTO;
import com.rodrigoguzman.tt_variety_store.exception.ResourceNotFoundException;
import com.rodrigoguzman.tt_variety_store.mapper.Mapper;
import com.rodrigoguzman.tt_variety_store.model.Product;
import com.rodrigoguzman.tt_variety_store.repository.IProductRepository;

@Service
public class ProductService implements IProductService {
    @Autowired
    IProductRepository productRepository;

    @Override
    public ProductDTO createProduct(Product product) {
        return Mapper.toDTO(productRepository.save(product));
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductDTO getProductById(Long id) {
        return Mapper.toDTO(productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id)));
    }

    @Override
    public ProductDTO updateProduct(Long id, Product product) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        if (product.getName() != null && !product.getName().isEmpty())
            existingProduct.setName(product.getName());

        if (product.getBrand() != null && !product.getBrand().isEmpty())
            existingProduct.setBrand(product.getBrand());

        if (product.getPrice() != null)
            existingProduct.setPrice(product.getPrice());

        if (product.getAvailableQuantity() != null)
            existingProduct.setAvailableQuantity(product.getAvailableQuantity());

        if (product.getSellsDetails() != null && !product.getSellsDetails().isEmpty())
            existingProduct.setSellsDetails(product.getSellsDetails());

        return Mapper.toDTO(productRepository.save(existingProduct));
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product nor found with id: " + id));

        productRepository.deleteById(id);
    }

    @Override
    public List<ProductDTO> getProductsLackOfStock() {
        return productRepository.findAllByAvailableQuantityLessThan(5.0).stream().map(Mapper::toDTO).toList();
    }
}