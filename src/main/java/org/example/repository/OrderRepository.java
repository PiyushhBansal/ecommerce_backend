package org.example.repository;

import org.example.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository // Instruction: "Spring, this is the Librarian for the Orders collection"
public interface OrderRepository extends MongoRepository<Order, String> {
    // This gives us .save(), .findById(), and .findAll() for free!
}