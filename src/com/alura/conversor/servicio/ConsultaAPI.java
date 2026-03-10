package com.alura.conversor.servicio;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaAPI {

    public double buscarConversion(String monedaBase, String monedaDestino) {

        String direccion = "https://v6.exchangerate-api.com/v6/581e5419b014413630de5dd6/pair/"
                + monedaBase + "/" + monedaDestino;

        HttpClient cliente = HttpClient.newHttpClient();

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(direccion))
                .GET()
                .build();

        try {
            HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());

            JsonElement elemento = JsonParser.parseString(respuesta.body());
            JsonObject objeto = elemento.getAsJsonObject();

            double tasa = objeto.get("conversion_rate").getAsDouble();

            return tasa;

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("No se pudo consultar la API.");
        }
    }
}
