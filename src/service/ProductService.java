package service;

import db.UserDb;
import db.dto.ProductDto;
import entiti.ProductEntiti;

public class ProductService {
    public void createProduct(ProductEntiti productEntiti){
        UserDb.product.add(productEntiti);

        System.out.println(productEntiti.getName());
        System.out.println(productEntiti.getColor());
        System.out.println(productEntiti.getPrice());
        System.out.println(UserDb.product);

        System.out.println("-------------");

    }
    public ProductDto getProduct(int id){
       ProductEntiti productEntiti = UserDb.product.get(id-1);

       ProductDto productDto = new ProductDto();
       productDto.setName(productEntiti.getName());
       productDto.setColor(productEntiti.getColor());
       productDto.setDelivery(productEntiti.isDelivery());
       return productDto;

    }

}











