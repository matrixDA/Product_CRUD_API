package com.elkabani.firstspringboot;

import com.elkabani.firstspringboot.entities.Category;
import com.elkabani.firstspringboot.entities.Product;
import com.elkabani.firstspringboot.repositories.CategoryRepository;
import com.elkabani.firstspringboot.services.CategoryService;
import org.aspectj.weaver.ast.Var;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstSpringBootApplication {

    public static void main(String[] args)
    {
      ApplicationContext context =  SpringApplication.run(FirstSpringBootApplication.class, args);
      //  var orderService = context.getBean(OrderService.class);
      //var  orderService = new OrderService(new StripePaymentService());
      //  orderService.placeOrder();

      //  var CategoryRepository = context.getBean(CategoryRepository.class);
//
//        var category = Category.builder()
//                .name("Electronics")
//                .build();
//
//        var product = Product.builder()
//                .name("Camera")
//                .price(199.99)
//                .build();
//
//        category.addProduct(product);
//        CategoryRepository.save(category);

       // var categoryService = context.getBean(CategoryService.class);
      //  categoryService.createCategoryWithProducts();
        //categoryService.deleteCategory();

//        var product2 = Product.builder()
//                .name("Headphones")
//                .price(499.99)
//                .build();
//
//        var category = CategoryRepository.findById(7L).orElseThrow();
//        System.out.println(category.getId() + " " + category.getName());
//
//        category.addProduct(product2);
//        CategoryRepository.save(category);


    }

}
