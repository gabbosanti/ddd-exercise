package it.unibo.ddd.exercises.products;

import java.time.Instant;
import java.util.Optional;

public interface Wharehouse {

    Iterable<Product> getAllProducts();

    Optional<Product> findProductById(ProductID id);

    Iterable<Product> findProductsByType(String type);

    void addNewProduct(Product product);

    void updateProduct(Product product);

    void removeProduct(Product product);
}
