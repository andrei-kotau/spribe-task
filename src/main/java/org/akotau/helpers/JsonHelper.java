package org.akotau.helpers;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class JsonHelper {

    public String toJson(Object obj) {
        try {
            return new ObjectMapper().writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException("Failed to cast object to json string", e);
        }
    }

    public <T> T to(Class<T> clazz, String data) {
        try {
            return new ObjectMapper().readValue(data, clazz);
        } catch (Exception e) {
            throw new RuntimeException("Failed to map json to 'class'", e);
        }
    }

    public <T> List<T> toList(Class<T> clazz, String data) {
        try {
            return new ObjectMapper().readerForListOf(clazz).readValue(data);
        } catch (Exception e) {
            throw new RuntimeException("Failed to map json to 'list'", e);
        }
    }
}
