package com.Ecommerce.demo.Controller;

import com.Ecommerce.demo.Model.Cart;
import com.Ecommerce.demo.dto.CartRequest;
import com.Ecommerce.demo.Service.CartServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartServices services;
    @PostMapping("/add")
    public Cart addtocart(@RequestBody CartRequest request){
        return services.addToCart(request);
    }
    @GetMapping("/user/{userId}")
    public List<Cart> getCart(@PathVariable Integer userId){
        return services.getCartByUser(userId);
    }
    @PutMapping("{cartId}")
    public Cart updateQuantity(@PathVariable Integer cartId,@RequestParam int quantity){
        return services.updateQuantity(cartId,quantity);
    }
    @DeleteMapping("{cartId}")
    public String delete(@PathVariable int cartId){
        return services.removeCart(cartId);
    }
}
