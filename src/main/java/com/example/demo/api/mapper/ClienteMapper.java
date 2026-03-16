package com.example.demo.api.mapper;

import com.example.demo.api.dto.ClienteDto;
import com.example.demo.api.dto.ClienteQueryDto;
import com.example.demo.domain.cliente.model.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClienteMapper {
    ClienteQueryDto toQueryDto (Cliente cliente);
    ClienteDto toDto(Cliente cliente);

}
