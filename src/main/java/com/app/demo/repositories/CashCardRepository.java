package com.app.demo.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.demo.models.Cashcard;

@Repository
public interface CashCardRepository extends JpaRepository<Cashcard, String> {
    Page<Cashcard> findAll(org.springframework.data.domain.Pageable pageable);
}
