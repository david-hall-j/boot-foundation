package com.cengage.mts.boot.test;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.core.io.ClassPathResource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;

/**
 * Utility class to load files from test resources.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class JsonFileLoader {

    private static final Gson GSON = new Gson();

    /**
     * Load a JSON file from test resources directory.
     * <p>
     *  Example:
     * </p>
     * <pre>
     * JsonElement jsonElement = JsonFileLoader.loadJsonFile("/test-file.json");
     * </pre>
     * @param path file path relative to test resources directory, e.g. "/test-file.json" or "files/other-file.json"
     * @return the file content as JsonElement
     */
    public static JsonElement loadJsonFile(String path) {
       return loadJsonFile(path, JsonElement.class);
    }

    /**
     * Load a JSON file from test resources directory and deserialize it into the specified class.
     * <p>
     *  Example:
     * </p>
     * <pre>
     * TestFilePojo testFilePojo = JsonFileLoader.loadJsonFile("/test-file.json", TestFilePojo.class);
     * </pre>
     * path file path relative to test resources directory, e.g. "/test-file.json" or "files/other-file.json"
     * @param cls the class to deserialize the file content into
     * @return the file content as an instance of the specified class
     * @param <T> the type of the class
     */
    public static <T> T loadJsonFile(String path, Class<T> cls) {
        try {
            try(final Reader reader = fileReader(path)) {
                return GSON.fromJson(reader, cls);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static Reader fileReader(String fileName) throws IOException {
        final ClassPathResource classPathResource = new ClassPathResource(fileName);
        return new BufferedReader(new InputStreamReader(classPathResource.getInputStream()));
    }

}
