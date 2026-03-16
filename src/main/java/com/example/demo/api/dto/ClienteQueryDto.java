package com.example.demo.api.dto;

import lombok.Data;
import tools.jackson.databind.JsonNode;

import java.time.LocalDate;

@Data
public class ClienteQueryDto {

    private Integer id;
    private String nome;
    private String documento;
    private LocalDate dataCadastro;

}
