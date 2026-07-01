package com.rutika.ecommerce.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rutika.ecommerce.entity.Cart;
import com.rutika.ecommerce.entity.CartItem;
import com.rutika.ecommerce.entity.Product;
import com.rutika.ecommerce.repository.CartItemRepository;
import com.rutika.ecommerce.repository.CartRepository;
import com.rutika.ecommerce.repository.ProductRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    public Cart getOrCreateCart(String userEmail) {

        Optional<Cart> existingCart =
                cartRepository.findByUserEmail(userEmail);

        if (existingCart.isPresent()) {
            return existingCart.get();
        }

        Cart cart = new Cart();
        cart.setUserEmail(userEmail);

        return cartRepository.save(cart);
    }

    public CartItem addProductToCart(
            String userEmail,
            Integer productId,
            Integer quantity
    ) {

        Cart cart = getOrCreateCart(userEmail);

        Product product = productRepository
                .findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(quantity);

        return cartItemRepository.save(item);
    }

    public List<CartItem> viewCart(String userEmail) {

        Cart cart = cartRepository
                .findByUserEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        return cartItemRepository.findByCart_Id(cart.getId());
    }

    public String removeProductFromCart(Integer cartItemId) {

        CartItem item = cartItemRepository
                .findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        cartItemRepository.delete(item);

        return "Product removed successfully";
    }

    @Transactional
    public String clearCart(String userEmail) {

        Cart cart = cartRepository
                .findByUserEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cartItemRepository.deleteByCart_Id(cart.getId());

        return "Cart cleared successfully";
    }
}