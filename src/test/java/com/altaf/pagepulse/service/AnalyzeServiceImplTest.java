package com.altaf.pagepulse.service;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AnalyzeServiceImplTest {

    private final AnalyzeService service = new AnalyzeServiceImpl();

    @Test
    void testInvalidUrl() {
        assertThrows(RuntimeException.class, () -> {
            service.analyze("abc");
        });
    }

    @Test
    void testEmptyUrl() {
        assertThrows(RuntimeException.class, () -> {
            service.analyze("");
        });
    }
}