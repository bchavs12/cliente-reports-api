package com.example.demo.commons.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.domain.Sort;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class DefaultRequestParams {

    private Integer pageNumber;
    private Integer pageSize;
    private Sort.Direction sortDirection;
    private String sortColumn;

    public Integer getPageNumber() {
        if (pageNumber == null) {
            pageNumber = 1;
        }

        if (pageNumber == 0) {
            throw new RuntimeException("pageNumber must start at 1");
        }
        return pageNumber - 1;
    }

    public Integer getPageSize() {
        return pageSize == null ? 10 : pageSize;
    }
}
