package com.Ecommerce.demo.Service;

import com.Ecommerce.demo.Model.Cart;
import com.Ecommerce.demo.dto.CartRequest;
import com.Ecommerce.demo.Model.Product;
import com.Ecommerce.demo.Model.User;
import com.Ecommerce.demo.Repositry.CartRepo;
import com.Ecommerce.demo.Repositry.ProductRepo;
import com.Ecommerce.demo.Repositry.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServices {
    @Autowired
    private CartRepo cartRepo;
    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private UserRepo userRepo;

    public Cart addToCart(CartRequest request) {

        User user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        Product product = productRepo.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product Not Found"));

        Cart cart = new Cart();

        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(request.getQuantity());

        return cartRepo.save(cart);
    }
    public List<Cart> getCartByUser(Integer userId){

        User user = userRepo.findById(Long.valueOf(userId))
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        return cartRepo.findByUser(user);

    }
    public Cart updateQuantity(Integer cartId,int quantity){

        Cart cart = cartRepo.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart Not Found"));

        cart.setQuantity(quantity);

        return cartRepo.save(cart);

    }
    public String removeCart(Integer id){
        cartRepo.deleteById(id);

        return "deleted successfull";
    }
    public String clearCart(Integer userId){

        User user = userRepo.findById(Long.valueOf(userId))
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        cartRepo.deleteByUser(user);

        return "Cart Cleared Successfully";

    }
}
