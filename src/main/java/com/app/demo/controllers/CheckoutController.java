package com.app.demo.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.demo.services.CheckoutService;
import com.stripe.model.Event;
import com.stripe.net.Webhook;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RequestMapping("/api/checkout")
public class CheckoutController {
    private final CheckoutService checkoutService;

    @Value("${stripe.webhook.secret}")
    private final String WebHookSecret;
    Event event;

    @PostMapping("/webhook")
    public void handleWebHook(@RequestHeader("Stripe-Signature") String signature, @RequestBody String payload) {

        event = validateStripeEvent(payload, signature);
        if("checkout.session.completed".equals(event.getType())) {
            // Handle successful checkout session here
        } 
        
    }

    private Event validateStripeEvent(String payload, String signature) {
        try {
            return Webhook.constructEvent(payload, signature, WebHookSecret);
        } catch (Exception e) {
            throw new RuntimeException("Invalid Stripe event: " + e.getMessage());
        }
    }
    
}
