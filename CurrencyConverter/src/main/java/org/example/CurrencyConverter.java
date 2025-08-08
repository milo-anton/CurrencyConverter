import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import org.json.JSONObject;

public class CurrencyConverter {

    private static final String API_KEY = "19c5643d2c484ee495c9108e";
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        HttpClient client = HttpClient.newHttpClient();

        System.out.println("Opciones de conversión:");
        System.out.println("1) USD a ARS");
        System.out.println("2) ARS a USD");
        System.out.print("Elige una opción: ");
        int opcion = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer

        String fromCurrency = "";
        String toCurrency = "";

        if (opcion == 1) {
            fromCurrency = "USD";
            toCurrency = "ARS";
        } else if (opcion == 2) {
            fromCurrency = "ARS";
            toCurrency = "USD";
        } else {
            System.out.println("Opción no válida");
            return;
        }

        System.out.print("Ingresa el valor que deseas convertir: ");
        double amount = scanner.nextDouble();

        // Hacer la petición a la API
        String url = API_URL + fromCurrency;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // Parsear JSON
        JSONObject json = new JSONObject(response.body());

        if (!json.getString("result").equals("success")) {
            System.out.println("Error al obtener los datos de la API");
            return;
        }

        JSONObject rates = json.getJSONObject("conversion_rates");
        double rate = rates.getDouble(toCurrency);
        double converted = amount * rate;

        System.out.printf("El valor de %.2f %s corresponde a %.2f %s\n", amount, fromCurrency, converted, toCurrency);
    }
}