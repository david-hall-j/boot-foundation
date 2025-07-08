package com.cengage.mts.boot.gson.adapters;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;

public abstract class NullableTypeAdapter<T> extends TypeAdapter<T> {

    protected abstract T readNonNull(JsonReader in) throws IOException;

    protected abstract void writeNonNull(JsonWriter out, T value) throws IOException;

    @Override
    public final T read(JsonReader in) throws IOException {
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        } else {
            return readNonNull(in);
        }
    }

    @Override
    public final void write(JsonWriter out, T value) throws IOException {
        if (value == null) {
            out.nullValue();
        } else {
            writeNonNull(out, value);
        }
    }
}
