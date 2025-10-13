package ecommerce.shopping_cart.service.Product;

import java.util.List;
import ecommerce.shopping_cart.model.Product;
import ecommerce.shopping_cart.Requests.AddProductRequests;
public interface IProductService {
    Product addProduct(AddProductRequests product);
    Product getProductById(Long id);
    Void deleteProductById(Long id);
    Void updateProduct(Product product, Long productId);
    List<Product> getAllProducts();
    List<Product> getProductsByCategoryId(Long categoryId);
    List<Product> getProductsByCategoryName(String categoryName);

    List<Product> getProductsByBrand(String brand);
    List<Product> getProductsByBrandAndCategory(String category, String brand);
    List<Product> getProductsByName(String name);
    List<Product> getProductsByBrandAndName(String brand, String name);
    Long countProductByBrandAndName(String brand, String name);
}

