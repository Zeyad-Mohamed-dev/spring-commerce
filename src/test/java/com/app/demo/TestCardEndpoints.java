package com.app.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import com.app.demo.configuration.AppConfig;
import com.app.demo.controllers.CashCardController;
import com.app.demo.repositories.CashCardRepository;
import com.app.demo.services.CashCardSerivce;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@WebMvcTest(CashCardController.class)
public class TestCardEndpoints {
    
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CashCardSerivce cardSerivce;

    @Test
    public void shouldReturn() throws Exception{
        this.mockMvc.perform(
            get("/cashcard")
        ).andExpect(
            status().isOk()
        );
    }
}
