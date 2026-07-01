package com.rutika.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import com.rutika.ecommerce.entity.Cart;
import com.rutika.ecommerce.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/create")
    public Cart createCart(

            @RequestParam String userEmail
    ) {

        return cartService.getOrCreateCart(userEmail);
    }
    
    @PostMapping("/add-product")
    public Object addProductToCart(

            @RequestParam String userEmail,

            @RequestParam Integer productId,

            @RequestParam Integer quantity

    ) {

        return cartService.addProductToCart(
                userEmail,
                productId,
                quantity
        );
    }
    
    @GetMapping("/view")
    public Object viewCart(

            @RequestParam String userEmail

    ) {

        return cartService.viewCart(userEmail);
    }
    
    @DeleteMapping("/remove")
    public String removeProductFromCart(

            @RequestParam Integer cartItemId

    ) {

        return cartService.removeProductFromCart(
                cartItemId
        );
    }
    
    @DeleteMapping("/clear")
    public String clearCart(

            @RequestParam String userEmail

    ) {

        return cartService.clearCart(
                userEmail
        );
    }

}