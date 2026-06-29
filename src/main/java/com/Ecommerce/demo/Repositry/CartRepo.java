package com.Ecommerce.demo.Repositry;

import com.Ecommerce.demo.Model.Cart;
import com.Ecommerce.demo.Model.Product;
import com.Ecommerce.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepo extends JpaRepository<Cart,Integer> {
    List<Cart> findByUser(User user);

    Optional<Cart> findByUserAndProduct(User user, Product product);

    void deleteByUser(User user);
}
