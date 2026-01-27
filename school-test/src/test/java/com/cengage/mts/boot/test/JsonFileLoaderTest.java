package com.cengage.mts.boot.test;

import com.google.gson.JsonElement;
import lombok.Data;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JsonFileLoaderTest {

    @Data
    static class TestFilePojo {
        private String foo;
    }

    @Test
    void loadFileAsClass() {
        TestFilePojo testFilePojo = JsonFileLoader.loadJsonFile("/test-file.json", TestFilePojo.class);
        assertThat(testFilePojo.getFoo()).isEqualTo("bar");
    }

    @Test
    void loadFileAsJsonElement() {
        JsonElement jsonElement = JsonFileLoader.loadJsonFile("/test-file.json");
        assertThat(jsonElement.toString().contains("\"foo\":\"bar\""));
    }

    @Test
    void loadFileNotFound() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            JsonFileLoader.loadJsonFile("bad.json", TestFilePojo.class);
        });
        assertThat(exception.getMessage()).contains("bad.json");
    }

}