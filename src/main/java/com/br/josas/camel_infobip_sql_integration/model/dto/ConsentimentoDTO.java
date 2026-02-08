package com.br.josas.camel_infobip_sql_integration.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConsentimentoDTO {

    private String nome;

    private String telefone;

    public ConsentimentoDTO() {
    }

    public ConsentimentoDTO(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }
}
