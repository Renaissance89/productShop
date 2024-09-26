package com.ak.product_review.service;



import com.ak.product_review.dto.ProductDto;
import com.ak.product_review.model.Product;
import com.ak.product_review.request.AddProductRequest;
import com.ak.product_review.request.ProductUpdateRequest;

import java.util.List;

public interface IProductService {
    Product addProduct(AddProductRequest product);
    Product getProductById(Long id);
    void deleteProductById(Long id);
    Product updateProduct(ProductUpdateRequest product, Long productId);
    List<ProductDto> getConvertedProducts(List<Product> products);
    List<Product> getAllProducts();
    ProductDto convertToDto(Product product);
}
