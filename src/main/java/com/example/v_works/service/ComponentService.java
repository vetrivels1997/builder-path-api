package com.example.v_works.service;


import com.example.v_works.dto.AvailableContentResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
public class ComponentService {

    private final ObjectMapper objectMapper;

    public ComponentService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public AvailableContentResponse getComponents() {
        try {
            ClassPathResource resource = new ClassPathResource("data/available-content.example.json");
            InputStream inputStream = resource.getInputStream();
            return objectMapper.readValue(inputStream, AvailableContentResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load components.json", e);
        }
    }
}
