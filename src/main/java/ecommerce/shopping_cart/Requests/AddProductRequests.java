package ecommerce.shopping_cart.Requests;

import java.math.BigDecimal;
import ecommerce.shopping_cart.model.Category;
import lombok.Data;
@Data
public class AddProductRequests {
private Long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private int inventory;
    private String description;
    private Category category;
}
