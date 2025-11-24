package com.example.backend.service;

import com.example.backend.models.SimpleUnitsDTO;
import com.google.gson.Gson;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Service
public class Parser {
    Gson gson = new Gson();

    public SimpleUnitsDTO parse() {

        try (InputStream inputStream = Parser.class.getClassLoader().getResourceAsStream("units.json")) {

            if (inputStream == null) {
                System.err.println("JSON file not found");
                throw new RuntimeException("JSON file not found");
            }

            String jsonContent = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            var toJavaObject = gson.fromJson(jsonContent, SimpleUnitsDTO.class);
            return toJavaObject;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
