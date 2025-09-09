import entiti.ProductEntiti;
import service.ProductService;
import service.UserService;

import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        ProductService productService = new ProductService();
        ProductEntiti productEntiti = new ProductEntiti(1, "samsung", "phone", "red", 400.9, true);
        ProductEntiti productEntiti1 = new ProductEntiti(2, "iphone", "phone", "white", 900.0, true);

        productService.createProduct(productEntiti);
        productService.createProduct(productEntiti1);

        System.out.println(productService.getProduct(1));
    }


}


//static olanda obyekt yaratmaga ehtiyac yoxdur



















