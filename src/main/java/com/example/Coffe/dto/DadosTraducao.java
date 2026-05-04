package com.example.Coffe.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DadosTraducao(@JsonAlias("responseData") DadosResposta dadosResposta) {
}
