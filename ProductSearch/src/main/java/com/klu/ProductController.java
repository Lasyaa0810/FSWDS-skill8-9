package com.klu;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.klu.exception.ProductNotFoundException;

@RestController
@CrossOrigin
@RequestMapping("/products")
public class ProductController {

    private final ProductRepo repo;

    public ProductController(ProductRepo repo) {
        this.repo = repo;
    }

    // ---------------- BASIC CRUD ----------------

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        return repo.save(product);
    }

    @GetMapping("/all")
    public List<Product> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    @PutMapping("/update/{id}")
    public Product update(@PathVariable Long id,
                          @RequestBody Product product) {
        product.setId(id);
        return repo.save(product);
    }

    @DeleteMapping("/deleteById/{id}")
    public String deleteById(@PathVariable Long id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }

    // ---------------- DERIVED QUERIES ----------------

    @GetMapping("/category/{category}")
    public List<Product> byCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    @GetMapping("/category/{category}/price/{price}")
    public List<Product> byCategoryAndPrice(@PathVariable String category,
                                            @PathVariable double price) {
        return repo.findByCategoryAndPriceGreaterThan(category, price);
    }

    @GetMapping("/or")
    public List<Product> byCategoryOrName(@RequestParam String category,
                                          @RequestParam String name) {
        return repo.findByCategoryOrName(category, name);
    }

    @GetMapping("/filter")
    public List<Product> between(@RequestParam double min,
                                 @RequestParam double max) {
        return repo.findByPriceBetween(min, max);
    }

    @GetMapping("/search")
    public List<Product> like(@RequestParam String keyword) {
        return repo.findByNameLike("%" + keyword + "%");
    }

    @GetMapping("/expensive/{price}")
    public List<Product> greaterThan(@PathVariable double price) {
        return repo.findByPriceGreaterThan(price);
    }

    @GetMapping("/count/{category}")
    public long count(@PathVariable String category) {
        return repo.countByCategory(category);
    }

    @GetMapping("/exists/{name}")
    public boolean exists(@PathVariable String name) {
        return repo.existsByName(name);
    }

    @DeleteMapping("/delete/{name}")
    public String delete(@PathVariable String name) {
        repo.deleteByName(name);
        return "Product deleted successfully";
    }

    @GetMapping("/sorted")
    public List<Product> sorted() {
        return repo.sortByPrice();
    }
    
    // ---------------- EXCEPTION QUERIES ----------------

    @GetMapping("/name/{name}")
    public Product byName(@PathVariable String name) {
        return repo.findByName(name)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product with name '" + name + "' not found"));
    }
}
