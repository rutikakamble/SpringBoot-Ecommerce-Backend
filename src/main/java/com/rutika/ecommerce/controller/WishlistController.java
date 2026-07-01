package com.rutika.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rutika.ecommerce.entity.Wishlist;
import com.rutika.ecommerce.service.WishlistService;

@RestController
@RequestMapping("/wishlist")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    @PostMapping("/add")
    public Wishlist addToWishlist(

            @RequestParam String userEmail,

            @RequestParam Integer productId

    ) {

        return wishlistService.addToWishlist(
                userEmail,
                productId
        );
    }

    @GetMapping("/view")
    public List<Wishlist> viewWishlist(

            @RequestParam String userEmail

    ) {

        return wishlistService.viewWishlist(
                userEmail
        );
    }

    @DeleteMapping("/remove")
    public String removeFromWishlist(

            @RequestParam Integer wishlistId

    ) {

        return wishlistService.removeFromWishlist(
                wishlistId
        );
    }
}