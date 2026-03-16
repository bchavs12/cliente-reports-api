package com.example.demo.commons.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Converter
public class JsonNodeConverter implements AttributeConverter<JsonNode, String> {
    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(JsonNode attribute) {
        if (attribute == null) {
            return null;
        }

        try {
            return mapper.writeValueAsString(attribute);
        } catch (Exception ex) {
            throw new RuntimeException("JSON NÃO CONVERTEU");
        }
    }

    @Override
    public JsonNode convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }

        try {
            return mapper.readTree(dbData);
        } catch (Exception ex) {
            // se não for JSON válido, vira texto
            return mapper.getNodeFactory().textNode(dbData);
        }
    }
}
