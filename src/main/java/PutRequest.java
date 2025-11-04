package org.example;

import java.net.URL; // Para la URL
import java.net.HttpURLConnection; // Para la conexión HTTP
import java.io.OutputStream; // Para enviar el JSON
import java.io.BufferedReader; // Para leer la respuesta
import java.io.InputStreamReader; // Para leer la respuesta

public class PutRequest {



    public void actualizarRecurso(String urlString, String jsonInputString) {
        try {
            // 1. Configurar la conexión
            URL url = new URL(urlString);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("PUT");
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(true); // Permite enviar un cuerpo

            // 2. Enviar el cuerpo JSON
            try (OutputStream os = con.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            // 3. Leer la respuesta
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream(), "utf-8"))) {
                StringBuilder response = new StringBuilder();
                String responseLine = null;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine.trim());
                }
                System.out.println("Respuesta PUT:");
                System.out.println(response.toString()); // Mostrar el recurso actualizado
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}