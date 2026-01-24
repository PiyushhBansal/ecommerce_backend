package org.example.repository;

import org.example.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository // Instruction: "Spring, this is the Librarian for the Database"
public interface ProductRepository extends MongoRepository<Product, String> {
    // No code needed here! Spring handles the Save, Find, and Delete for us.
}