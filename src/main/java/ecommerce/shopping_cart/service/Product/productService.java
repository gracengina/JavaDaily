package ecommerce.shopping_cart.service.Product;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ecommerce.shopping_cart.Requests.AddProductRequests;
import ecommerce.shopping_cart.exceptions.ProductNotFoundException;
import ecommerce.shopping_cart.model.Product;
import ecommerce.shopping_cart.repository.ProductRepository;

@Service
public class productService implements IProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void addProduct( AddProductRequests request) {
        return AddProductRequests.findById(id);
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found!"));
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Void deleteProductById(Long id) {
        productRepository.findById(id)
                .ifPresentOrElse(productRepository::delete,
                        () -> { throw new ProductNotFoundException("Product not found!"); });
        return null;
    }

    @Override
    public Void updateProduct(Product product, Long productId) {
        Product existing = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found!"));
        // You would update fields here, e.g.:
        existing.setName(product.getName());
        existing.setBrand(product.getBrand());
        existing.setCategory(product.getCategory());
        existing.setPrice(product.getPrice());

        productRepository.save(existing);
        return null;
    }

    @Override
    public List<Product> getProductsByCategoryId(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepository.findByCategoryName(categoryName);
    }

    @Override
    public List<Product> getProductsByBrand(String brand) {
        return productRepository.findByBrand(brand);
    }

    @Override
    public List<Product> getProductsByBrandAndCategory(String category, String brand) {
        return productRepository.findByBrandAndCategory(brand, category);
    }

    @Override
    public List<Product> getProductsByName(String name) {
        return productRepository.findByName(name);
    }

    @Override
    public List<Product> getProductsByBrandAndName(String brand, String name) {
        return productRepository.findByBrandAndName(brand, name);
    }

    @Override
    public Long countProductByBrandAndName(String brand, String name) {
        return productRepository.countByBrandAndName(brand, name);
    }
}
