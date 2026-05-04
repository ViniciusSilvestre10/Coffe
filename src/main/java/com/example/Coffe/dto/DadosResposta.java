package com.example.Coffe.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DadosResposta(
        @JsonAlias("translatedText") String textoTraduzido
) {}
