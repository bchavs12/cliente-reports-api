package com.example.demo.domain.cliente.repository;

import com.example.demo.api.dto.ClienteFilterDto;
import com.example.demo.domain.cliente.model.Cliente;
import jakarta.persistence.criteria.Predicate;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ClienteSpecs {
    
    public static Specification<Cliente> defaultFilter(ClienteFilterDto filterDto) {
        return (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            Optional.ofNullable(filterDto).ifPresent(filter -> {
                Optional.ofNullable(filter.getId())
                        .ifPresent(id -> predicates.add(builder.equal(root.get("id"), id)));
            });
            
            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
    
}
