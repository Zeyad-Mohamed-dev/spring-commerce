package com.app.demo.services;

import com.app.demo.exceptions.OrderNotFoundExcetpion;
import com.app.demo.models.Cart;
import com.app.demo.models.Order;
import com.app.demo.models.OrderItem;
import com.app.demo.models.Product;
import com.app.demo.repositories.CartRepository;
import com.app.demo.repositories.OrderRepository;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CheckoutService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;

    public CheckoutService(CartRepository cartRepository, OrderRepository orderRepository) {
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
    }

    public String createCheckoutSession(Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new IllegalArgumentException("Cart not found"));

        List<Product> products = cart.getProducts();
        if (products == null || products.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }
        Order order = new Order();
        order.setUser(cart.getUser()); 

        List<SessionCreateParams.LineItem> lineItems = new ArrayList<>();
        for (Product product : products) {
            long unitPriceInCents = (long) (product.getPrice() * 100);
            OrderItem item = new OrderItem();
                item.setOrder(order);
                item.setProduct(product);
                item.setProductName(product.getName());
                item.setPriceAtPurchase(unitPriceInCents);
                item.setQuantity(product.getQuantity());
                order.getItems().add(item);
            SessionCreateParams.LineItem lineItem = SessionCreateParams.LineItem.builder()
                    .setPriceData(SessionCreateParams.LineItem.PriceData.builder()
                            .setCurrency("usd")
                            .setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                    .setName(product.getName())
                                    .setDescription(product.getDescription())
                                    .build())
                            .setUnitAmount((long) (product.getPrice() * 100))
                            .build())
                    .setQuantity((long) product.getQuantity())
                    .build();
            lineItems.add(lineItem);
        }
        orderRepository.save(order);
        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .putMetadata("order_id", order.getId().toString())
                .setSuccessUrl("http://localhost:3000/success?"+order.getId().toString())
                .setCancelUrl("http://localhost:3000/cancel")
                .addAllLineItem(lineItems)
                .build();

        try {
            Session session = Session.create(params);
            return session.getUrl();
        } catch (Exception e) {
            throw new RuntimeException("Failed to create checkout session", e);
        }
    }

    public void handleCheckoutSessionCompleted(Session session) {
        // Logic to handle successful payment, e.g., update order status, send confirmation email, etc.
        UUID orderId = UUID.fromString(session.getMetadata().get("order_id"));
        Order order = orderRepository.findById(orderId).orElseThrow(
            () -> new OrderNotFoundExcetpion("Order not found for ID: " + orderId)
        );
        order.setStatus("PAID");
        orderRepository.save(order);
    }
}