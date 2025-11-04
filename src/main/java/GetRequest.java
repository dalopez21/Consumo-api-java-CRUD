package org.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

public class GetRequest {

    public void obtenerUsuarios(String urlEndpoint) {

        HttpClient cliente = HttpClient.newBuilder().build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlEndpoint))
                .GET() // Especificamos el método GET
                .header("Accept", "application/json") // Avisamos que queremos JSON
                .build();


        try {
            HttpResponse<String> response = cliente.send(request, BodyHandlers.ofString());
            System.out.println("--- Petición GET Moderna a: " + urlEndpoint + " ---");
            System.out.println("Código de Estado: " + response.statusCode());

            if (response.statusCode() == 200) {
                System.out.println("Respuesta del JSONPlaceholder:");
                System.out.println(response.body().substring(0, 500) + "...");
            } else {
                System.err.println("Error en la petición. Status: " + response.statusCode());
            }

        } catch (Exception e) {
            System.err.println("Ocurrió un error de conexión o IO: " + e.getMessage());
            e.printStackTrace();
        }
    }
}