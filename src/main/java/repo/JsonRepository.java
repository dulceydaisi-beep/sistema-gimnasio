package com.example.gimnasio.repo;

import com.example.gimnasio.factory.ClaseGimnasioFactory;
import com.example.gimnasio.model.ClaseGimnasio;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class JsonRepository<T> {

    private String fileName;
    private List<T> data;
    private Type typeList;

    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, (JsonSerializer<LocalDateTime>) (src, typeOfSrc, context) ->
                    new JsonPrimitive(src.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)))
            .registerTypeAdapter(LocalDateTime.class, (JsonDeserializer<LocalDateTime>) (json, typeOfT, context) ->
                    LocalDateTime.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE_TIME))
            .setPrettyPrinting()
            .create();

    public JsonRepository(String fileName, Type typeList) {
        this.fileName = fileName;
        this.typeList = typeList;
        this.data = cargarDesdeJson();
    }

    public void guardar(T objeto) {
        data.add(objeto);
        guardarEnJson();
    }

    public List<T> obtenerTodos() {
        return data;
    }

    private List<T> cargarDesdeJson() {
        try (FileReader reader = new FileReader(fileName)) {

            List<T> listaJson = gson.fromJson(reader, typeList);
            if (listaJson == null) return new ArrayList<>();

            // Si no es clases.json, se devuelve directo
            if (!fileName.contains("clases")) {
                return listaJson;
            }

            // Reconstrucción de clases usando Factory
            List<T> listaReconstruida = new ArrayList<>();
            ClaseGimnasioFactory factory = new ClaseGimnasioFactory();

            for (Object obj : listaJson) {
                JsonObject jsonObj = gson.toJsonTree(obj).getAsJsonObject();

                String tipo = jsonObj.get("tipo").getAsString();
                String nivel = jsonObj.get("nivel").getAsString();
                double precio = jsonObj.get("precioBase").getAsDouble();

                ClaseGimnasio clase = factory.reconstruirClase(tipo, nivel, precio);
                listaReconstruida.add((T) clase);
            }

            return listaReconstruida;

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private void guardarEnJson() {
        try (FileWriter writer = new FileWriter(fileName)) {
            gson.toJson(data, writer);
            System.out.println("✅ Datos guardados en " + fileName);
        } catch (IOException e) {
            System.out.println("❌ Error guardando en JSON: " + e.getMessage());
        }
    }
}


