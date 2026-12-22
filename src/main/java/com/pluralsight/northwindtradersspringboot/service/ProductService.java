package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Category;
import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.repository.CategoryRepository;
import com.pluralsight.northwindtradersspringboot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    //creating the property for the repository
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    //the constructor that the repository is pass in to.
    public ProductService(ProductRepository productRepository,  CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Product> getAllProducts(){
        //use the repository to get all the products from the DB
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
       return productRepository.findById(id);
    }

    public Product createProduct(Product product) {

        //check the categoryid sent in if it's there
        //if the category sent in is not noll we need to handle it
        if(product.getCategory() != null) {
            Long categoryId = product.getCategory().getCategoryId();
            Optional<Category> category = categoryRepository.findById(categoryId);

            if(category.isPresent()) {
                product.setCategory(category.get());
            }
        }

        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product product) {

        //get the product we are tyring to update from the DB or say we couldnt find it
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found"));

        //update the exisiting product with the data from the updated data passed in

        if(product.getName() != null) {
            existingProduct.setName(product.getName());
        }

        //if the category was sent on an update set it on the product
        if(product.getCategory() != null) {
            Long categoryId = product.getCategory().getCategoryId();
            Optional<Category> category = categoryRepository.findById(categoryId);

            if(category.isPresent()) {
                existingProduct.setCategory(category.get());
            }
        }

        if(product.getPrice() != null) {
            existingProduct.setPrice(product.getPrice());
        }

        //save the existing product with the updates
        return productRepository.save(existingProduct);

    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

}
