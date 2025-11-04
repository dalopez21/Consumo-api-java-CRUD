package org.example;

import java.net.URL;
import java.net.HttpURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class DeleteRequest {

    public void eliminarRecurso(String urlString) {
        try {
            // 1. Configurar la conexión
            URL url = new URL(urlString);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            // ¡La clave es establecer el método a DELETE!
            con.setRequestMethod("DELETE");

            // El DELETE no suele requerir el Content-Type, pero lo pondremos por si acaso
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(false); // No enviaremos un cuerpo

            // 2. Ejecutar y leer la respuesta
            // La respuesta de un DELETE exitoso suele ser 200 OK o 204 No Content.
            int responseCode = con.getResponseCode();
            System.out.println("Código de Respuesta DELETE: " + responseCode);

            if (responseCode == HttpURLConnection.HTTP_OK || responseCode == HttpURLConnection.HTTP_NO_CONTENT) {
                System.out.println("Recurso eliminado exitosamente.");
            } else {
                // Si la API devuelve un cuerpo en caso de éxito o error (no común en DELETE), lo leemos
                try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getErrorStream() != null ? con.getErrorStream() : con.getInputStream()))) {
                    StringBuilder response = new StringBuilder();
                    String responseLine;
                    while ((responseLine = br.readLine()) != null) {
                        response.append(responseLine.trim());
                    }
                    if (response.length() > 0) {
                        System.out.println("Mensaje de respuesta:");
                        System.out.println(response.toString());
                    }
                } catch (Exception e) {
                    // Ignorar errores al leer si no hay contenido
                }
            }

        } catch (IOException e) {
            System.err.println("Error de conexión o IO al intentar DELETE:");
            e.printStackTrace();
        }
    }
}