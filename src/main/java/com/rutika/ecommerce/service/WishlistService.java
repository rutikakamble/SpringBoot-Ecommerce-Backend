package com.rutika.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rutika.ecommerce.entity.Product;
import com.rutika.ecommerce.entity.Wishlist;
import com.rutika.ecommerce.repository.ProductRepository;
import com.rutika.ecommerce.repository.WishlistRepository;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private ProductRepository productRepository;

    public Wishlist addToWishlist(
            String userEmail,
            Integer productId
    ) {

        Product product = productRepository
                .findById(productId)

                .orElseThrow(
                        () -> new RuntimeException(
                                "Product not found"
                        )
                );

        Wishlist wishlist =
                new Wishlist();

        wishlist.setUserEmail(
                userEmail
        );

        wishlist.setProduct(
                product
        );

        return wishlistRepository.save(
                wishlist
        );
    }
    
    public List<Wishlist> viewWishlist(
            String userEmail
    ) {

        return wishlistRepository
                .findByUserEmail(
                        userEmail
                );
    }
    
    public String removeFromWishlist(
            Integer wishlistId
    ) {

        Wishlist wishlist = wishlistRepository

                .findById(wishlistId)

                .orElseThrow(
                        () -> new RuntimeException(
                                "Wishlist item not found"
                        )
                );

        wishlistRepository.delete(
                wishlist
        );

        return "Product removed from wishlist";
    }
    

}