package com.cengage.mts.boot.gson.adapters;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;
import java.time.ZoneId;

public class ZoneIdTypeAdapter extends TypeAdapter<ZoneId> {
    @Override
    public void write(JsonWriter jsonWriter, ZoneId zoneId) throws IOException {
        jsonWriter.value(zoneId.toString());
    }

    @Override
    public ZoneId read(JsonReader jsonReader) throws IOException {
        return ZoneId.of(jsonReader.nextString());
    }
}
