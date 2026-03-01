package com.app.demo.controllers;

import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.smartcardio.Card;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

import com.app.demo.dtos.CardDto;
import com.app.demo.models.Cashcard;
import com.app.demo.services.CashCardSerivce;

import ch.qos.logback.classic.joran.action.LevelAction;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/cashcard")
public class CashCardController {
    private final CashCardSerivce service;
    public CashCardController(CashCardSerivce service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Cashcard>> findAllCashCards(@RequestParam(value = "page", defaultValue = "0") int page) {
        return ResponseEntity.ok(service.findAllCashcards(Optional.of( page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getCashCard(@PathVariable String id) {
        System.out.println(id);
        return ResponseEntity.ok("Get cash card");
    }

    @PostMapping
    public ResponseEntity<Cashcard> postMethodName(@RequestBody CardDto cardToSave) {
        //TODO: process POST request
        Cashcard createdCard = service.createCard(cardToSave);
        return ResponseEntity.status(201).body(createdCard);
    }
    
    
    
}
