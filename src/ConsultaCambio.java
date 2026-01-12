import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaCambio {

    public double buscaCambio(String cambio1, String cambio2, double valor) {
        var apiKey = "2567c1a59fb0aa77f4c8f3b3";
        //URI endereco = URI.create("https://v6.exchangerate-api.com/v6/2567c1a59fb0aa77f4c8f3b3/pair/EUR/GBP");
        URI endereco = URI.create("https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" + cambio1 + "/" + cambio2);

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(endereco)
                .GET()
                .build();

        try {
            HttpResponse<String> resposta = client.send(requisicao, HttpResponse.BodyHandlers.ofString());

            JsonElement elemento = JsonParser.parseString(resposta.body());
            JsonObject objectRoot = elemento.getAsJsonObject();

            double taxa = objectRoot.get("conversion_rate").getAsDouble();

            return taxa * valor;

            //return new Gson().fromJson(resposta.body(), Cambio.class);

        } catch (Exception e) {
            throw new RuntimeException("Erro: Não foi possível realizar a consulta do cambio.");
        }
    }
}
