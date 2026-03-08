package edu.hitam.ecommerce.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import edu.hitam.ecommerce.model.Product;

public interface ProductRepository extends MongoRepository<Product, String> {

}
