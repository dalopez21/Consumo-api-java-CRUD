package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Métodos HTTP con JSONPlaceholder");
        System.out.println("\n--- Probando GET Request ---");

        GetRequest peticion = new GetRequest();
        peticion.obtenerUsuarios("https://jsonplaceholder.typicode.com/users");
        System.out.println("-----------------------------------------------");
        System.out.println("-----------------------------------------------");


        System.out.println("\n--- Probando POST Request ---");

        String nuevoPostJson = "{" +
                "\"title\": \"Mi Post de Prueba con Java\"," +
                "\"body\": \"El cuerpo creado desde la ide de IntelliJ desde mi casa\"," +
                "\"userId\": 99" +
                "}";

        PostRequest peticionPost = new PostRequest();

        // Ejecutar el método POST
        peticionPost.crearRecurso("https://jsonplaceholder.typicode.com/posts", nuevoPostJson);

        System.out.println("\n-------------------------------------------");
        System.out.println("---------------------------------------------");


        System.out.println("\n--- Probando PUT Request ---");

        String jsonPut = "{" +
                "\"id\": 1," + // Se incluye el ID del recurso a actualizar
                "\"title\": \"Título Actualizado con PUT\"," +
                "\"body\": \"Este es el nuevo cuerpo, ¡el viejo ha sido reemplazado!\"," +
                "\"userId\": 99" +
                "}";
        PutRequest peticionPut = new PutRequest();

        // Ejecutar el método PUT
        System.out.println("--- Ejecutando PUT para actualizar el recurso con ID 1 ---");
        peticionPut.actualizarRecurso("https://jsonplaceholder.typicode.com/posts/1", jsonPut);
        System.out.println("\n");

        System.out.println("\n-------------------------------------------");
        System.out.println("---------------------------------------------");

        System.out.println("\n--- Probando DELETE Request ---");

        DeleteRequest peticionDelete = new DeleteRequest();

        // Ejecutar el método DELETE
        System.out.println("--- Ejecutando DELETE para eliminar el recurso con ID 1 ---");
        peticionDelete.eliminarRecurso("https://jsonplaceholder.typicode.com/posts/1");
        System.out.println("\n");
    }
}