package com.example.demo.commons.utils;

import com.example.demo.commons.requests.DefaultRequestParams;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;

@UtilityClass
@Slf4j
public class RequestUtils {

    public static PageRequest getPageRequest(DefaultRequestParams request) {
        if (request.getSortColumn() == null || request.getSortDirection() == null) {
            return PageRequest.of(request.getPageNumber(), request.getPageSize());
        }
        return PageRequest.of(request.getPageNumber(), request.getPageSize(), request.getSortDirection(), request.getSortColumn());
    }

}
