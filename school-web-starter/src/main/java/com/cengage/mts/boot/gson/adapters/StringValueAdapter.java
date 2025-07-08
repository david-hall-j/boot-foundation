package com.cengage.mts.boot.gson.adapters;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;
import java.util.function.Function;

public class StringValueAdapter<T> extends NullableTypeAdapter<T> {

    private final Function<String, T> parser;

    public static <T> TypeAdapter<T> parsed(Function<String, T> parser) {
        return new StringValueAdapter<>(parser);
    }

    private StringValueAdapter(Function<String, T> parser) {
        this.parser = parser;
    }

    @Override
    protected final T readNonNull(JsonReader in) throws IOException {
        return parser.apply(in.nextString());
    }

    @Override
    protected final void writeNonNull(JsonWriter out, T value) throws IOException {
        out.value(value.toString());
    }
}
