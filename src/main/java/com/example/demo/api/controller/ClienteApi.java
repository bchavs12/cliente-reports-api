package com.example.demo.api.controller;


import com.example.demo.api.dto.ClienteDto;
import com.example.demo.api.dto.ClienteFilterDto;
import com.example.demo.api.dto.ClienteQueryDto;
import com.example.demo.api.mapper.ClienteMapper;
import com.example.demo.commons.requests.DefaultRequestParams;
import com.example.demo.commons.responses.DefaultPaginationResponse;
import com.example.demo.domain.cliente.service.ClienteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RequestMapping("/v1/clientes")
public class ClienteApi {

    private final ClienteService service;
    private final ClienteMapper mapper;

    @ResponseStatus(HttpStatus.OK)
    @GetMapping(value = "/cliente/{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public ClienteDto findById(@PathVariable Integer id) {
        return mapper.toDto(service.findByIdOrFail(id));
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE})
    public DefaultPaginationResponse<ClienteQueryDto> findAll(DefaultRequestParams params, ClienteFilterDto filterDto) {
        return service.findAll(params, filterDto);
    }

}
