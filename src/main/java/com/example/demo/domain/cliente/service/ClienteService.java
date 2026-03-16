package com.example.demo.domain.cliente.service;

import com.example.demo.api.dto.ClienteFilterDto;
import com.example.demo.api.dto.ClienteQueryDto;
import com.example.demo.api.mapper.ClienteMapper;
import com.example.demo.commons.requests.DefaultRequestParams;
import com.example.demo.commons.responses.DefaultPaginationResponse;
import com.example.demo.commons.utils.RequestUtils;
import com.example.demo.domain.cliente.model.Cliente;
import com.example.demo.domain.cliente.repository.ClienteRepository;
import com.example.demo.domain.cliente.repository.ClienteSpecs;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;
    private final ClienteMapper mapper;

    public Optional<Cliente> findById(Integer id) {
        log.debug("into findById method");

        return repository.findById(id);
    }

    public Cliente findByIdOrFail(Integer id) {
        log.debug("into findByIdOrFall method");

        return this.findById(id).orElseThrow(() -> new RuntimeException("Entidade não encontrada"));
    }

    public DefaultPaginationResponse<ClienteQueryDto> findAll(DefaultRequestParams params, ClienteFilterDto filter) {
        log.debug("into findAll method");
        Specification<Cliente> specification = ClienteSpecs.defaultFilter(filter);
        Page<Cliente> page = repository.findAll(specification, RequestUtils.getPageRequest(params));
        List<ClienteQueryDto> records = page.getContent().stream().map(mapper::toQueryDto).collect(Collectors.toList());

        return DefaultPaginationResponse.<ClienteQueryDto>builder()
                .pageNumber(params.getPageNumber())
                .totalPages(page.getTotalPages())
                .totalRecords(page.getTotalElements())
                .pageSize(page.getContent().size())
                .records(records)
                .build();
    }

}
