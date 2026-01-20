package dev.jain.myfirstspringapp.services;

import dev.jain.myfirstspringapp.dto.CreateProductRequestDto;
import dev.jain.myfirstspringapp.exception.ProductNotFoundException;
import dev.jain.myfirstspringapp.models.Product;
import dev.jain.myfirstspringapp.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(String name,
                                 String description,
                                 Double price,
                                 String category){
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setCategory(category);

        return productRepository.save(product);
    }


    public Product getProductById (Long id){
        return productRepository.findById(id).get();
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product updateProduct(Long id,
                                 String name,
                                 String description,
                                 Double price,
                                 String category) throws ProductNotFoundException {

        Optional <Product> optionalProduct = productRepository.findById(id);
        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product not found");
        }Product product = optionalProduct.get();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setCategory(category);

        return productRepository.save(product);
    }

    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }

    public Product partialUpdate(Long id,
                                 String name,
                                 String description,
                                 Double price,
                                 String category) throws ProductNotFoundException {
        Optional <Product> optionalProduct = productRepository.findById(id);
        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product not found");
        }Product product = optionalProduct.get();
        if (name != null) {
            product.setName(name);
        }
        if (description != null) {
            product.setDescription(description);
        }
        if (price != null) {
            product.setPrice(price);
        }
        if (category != null) {
            product.setCategory(category);
        }
        return productRepository.save(product);
    }
}


