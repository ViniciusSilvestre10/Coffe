package com.example.Coffe.controller;


import com.example.Coffe.dto.FrasesDTO;
import com.example.Coffe.model.Frases;
import com.example.Coffe.repository.FrasesRepository;
import jakarta.persistence.Id;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/series")
public class FrasesController {

    FrasesRepository repository;

    public FrasesController(FrasesRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/frases")
    public FrasesDTO obterFrases(){
        Frases frase = repository.buscarFraseAleatoria();

        return new FrasesDTO(frase.getTitulo(), frase.getFrase(), frase.getPersonagem(), frase.getPoster());

    }

}
