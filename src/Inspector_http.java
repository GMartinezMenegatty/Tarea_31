
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.Scanner;

public class Inspector_http {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una URL: ");
        String url = sc.nextLine();

        try {

            HttpClient cliente = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(4))
                    .build();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();

            HttpResponse<String> response = cliente.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            int codigo = response.statusCode();

            System.out.println("\nResultado de la petición HTTP:");
            System.out.println("Código HTTP: " + codigo);

            if (codigo >= 200 && codigo < 300) {
                System.out.println("Éxito");
            } else if (codigo >= 300 && codigo < 400) {
                System.out.println("Redirección");
            } else if (codigo >= 400 && codigo < 500) {
                System.out.println("Error del cliente");
            } else if (codigo >= 500 && codigo < 600) {
                System.out.println("Error del servidor");
            } else {
                System.out.println("Código no habitual");
            }

            System.out.println("Número de caracteres: " + response.body().length());

            if (codigo == 200) {

                try (FileWriter escritor = new FileWriter("pagina.html")) {

                    escritor.write(response.body());

                    System.out.println("Página guardada correctamente en pagina.html");

                } catch (IOException e) {
                    System.out.println("Error al guardar el archivo HTML.");
                }
            }

        } catch (IllegalArgumentException e) {
            System.out.println("La URL no tiene un formato válido.");

        } catch (HttpTimeoutException e) {
            System.out.println("La petición ha superado el tiempo máximo de espera.");

        } catch (IOException e) {
            System.out.println("No se pudo establecer la conexión o recibir respuesta.");

        } catch (InterruptedException e) {
            System.out.println("La petición fue interrumpida.");
        }
        sc.close();
    }
}
