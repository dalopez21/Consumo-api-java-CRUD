package org.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;

public class PostRequest {

    public void crearRecurso(String urlEndpoint, String jsonBody) {

        HttpClient cliente = HttpClient.newBuilder().build();

        // 1. Construir la solicitud (Request)
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlEndpoint))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(jsonBody))
                .build();


        try {
            // 2. Enviar la solicitud (bloqueante)
            HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());

            // 3. Imprimir el resultado
            System.out.println("--- Petición POST a: " + urlEndpoint + " ---");
            System.out.println("Datos Enviados: " + jsonBody.substring(0, 30) + "...");
            System.out.println("Código de Estado: " + response.statusCode());

            // Un POST exitoso en JSONPlaceholder devuelve 201 (Created)
            if (response.statusCode() == 201) {
                System.out.println("Recurso creado exitosamente. Respuesta del Servidor:");
                System.out.println(response.body());
            } else {
                System.err.println("Error al crear recurso. Status: " + response.statusCode());
                System.err.println("Respuesta: " + response.body());
            }

        } catch (Exception e) {
            System.err.println("Ocurrió un error al realizar la petición POST: " + e.getMessage());
            e.printStackTrace();
        }
    }
}