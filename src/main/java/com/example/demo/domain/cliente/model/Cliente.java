package com.example.demo.domain.cliente.model;

import com.example.demo.commons.converters.JsonNodeConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.JsonNode;

import java.time.LocalDate;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(schema = "public", name = "clientes")
public class Cliente {

    @Id
    @Column(name = "id")
    @SequenceGenerator(name = "ClienteGen", sequenceName = "clientes_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ClienteGen")
    private Integer id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "documento")
//    @Convert(converter = JsonNodeConverter.class)
    private String documento;

    @Column(name = "data_cadastro")
    private LocalDate dataCadastro;

}
