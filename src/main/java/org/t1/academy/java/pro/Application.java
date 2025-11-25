package org.t1.academy.java.pro;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.t1.academy.java.pro.dto.ProductDto;
import org.t1.academy.java.pro.dto.UserDto;
import org.t1.academy.java.pro.model.ProductType;
import org.t1.academy.java.pro.service.ProductService;
import org.t1.academy.java.pro.service.UserService;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@SpringBootApplication
public class Application implements CommandLineRunner {

    private final UserService userService;
    private final ProductService productService;

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) {
        UserDto user1 = userService.createUser("Владлен Петров");
        UserDto user2 = userService.createUser("Андрей Смирнов");
        UserDto user3 = userService.createUser("Светлана Светличная");
        System.out.printf("Созданы пользователи: %s, %s%n", user1, user2);

        System.out.printf("Пользователь с id=%s: %s%n", 2L, userService.getUserById(2L));

        System.out.printf("Все пользователи: %s%n", userService.getAllUsers());

        user1.setUsername("Владлен Иванов");
        UserDto updated = userService.updateUser(user1);
        System.out.printf("Пользователь Владлен Петров обновлен на: %s%n", updated);

        List<UserDto> found = userService.searchUsers("Андрей Смирнов");
        System.out.printf("Результат поиск пользователя по имени 'Андрей Смирнов' %s: ", found);

        boolean deleted = userService.deleteUser(user2.getId());
        System.out.printf("Удалён пользователь с id=%s: %s%n", user2.getId(), deleted);

        System.out.println("Все пользователи: " + userService.getAllUsers());

        ProductDto account = new ProductDto(null,
                        "ACCOUNT_001",
                        new BigDecimal("7777.00"),
                        ProductType.ACCOUNT,
                        user3.getId());
        productService.saveProduct(account);

        ProductDto card = new ProductDto();
        card.setAccountNumber("CARD_001");
        card.setBalance(new BigDecimal("333.00"));
        card.setProductType(ProductType.CARD);
        card.setUserId(user3.getId());
        productService.saveProduct(card);
        System.out.println("Продукты пользователя: " + productService.getProductsByUserId(user3.getId()));
    }
}