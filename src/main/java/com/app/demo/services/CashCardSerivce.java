package com.app.demo.services;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.app.demo.dtos.CardDto;
import com.app.demo.models.Cashcard;
import com.app.demo.repositories.CashCardRepository;

@Service
public class CashCardSerivce {
    private final CashCardRepository repository;
    private final ModelMapper mapper;
    public CashCardSerivce(CashCardRepository cashCardRepository, ModelMapper mapper) {
        this.repository = cashCardRepository;
        this.mapper = mapper;
    }
    
    // public List<Cashcard> getAllCashCards() {
    //     return repository.findAll();
    // }

    public List<Cashcard> findAllCashcards(Optional<Integer> params) {
        int pageToGet = params.orElse(0);
        Pageable pageable = PageRequest.of(pageToGet, 10);
        return repository.findAll(pageable).getContent();
    }
    public Cashcard getCashcardById(String id){
        return repository.findById(id).orElse( null);
    }

    public Cashcard deleteCashCardById(String id) {
        Cashcard cardExist = getCashcardById(id);
        if(cardExist == null) return null;
        repository.deleteById(id);
        return cardExist;
    }

    public Cashcard createCard(CardDto cardDto) {
        Cashcard card = mapDtoToEntity(cardDto);
        return repository.save(card);
    }

    private Cashcard mapDtoToEntity(CardDto dto) {
        return mapper.map(dto, Cashcard.class);
    }

    public CardDto mapEntityToDto(Cashcard card) {
        return mapper.map(card, CardDto.class);
    }
}
