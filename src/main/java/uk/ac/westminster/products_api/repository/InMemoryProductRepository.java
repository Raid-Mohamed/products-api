package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;
import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        // Create seed products
        save(new DigitalProduct(null, "Laptop", 150000.0, "download/cat.pdf", 10.5));
        save(new DigitalProduct(null, "Mouse", 2500.0, "download/dog.pdf", 20.5));
        save(new PhysicalProduct(null, "Keyboard", 5000.0, 30.2, "3"));
    }

    @Override
    public Product save(Product product) {

        // (a) If the product has no ID, assign one
        if (product.getId() == null) {
            product.setId(nextId++);
        }

        // (b) Store the product in the map
        store.put(product.getId(), product);

        // (c) Return the product
        return product;
    }

    @Override
    public List<Product> findAll() {
        // Return a copy of all products
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        // Return product if it exists, otherwise empty
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        // Remove the product using its ID
        store.remove(id);
    }
}
