package com.example.backend.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParserTest {
    Parser parser = new Parser();
    @Test
    void parseTest() {
        parser.parse();
        System.out.println(parser.parse());
    }
}