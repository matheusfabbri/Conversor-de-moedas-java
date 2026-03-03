import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoeda {
    public double obterTaxa(String moedaBase, String moedaAlvo) {
        // Sua chave já inserida aqui
        String endereco = "https://v6.exchangerate-api.com/v6/1f0a3896fb62ed8c8f97d86b/latest/" + moedaBase;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endereco)).build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Moedas moedas = new Gson().fromJson(response.body(), Moedas.class);
            return moedas.getTaxa(moedaAlvo);
        } catch (Exception e) {
            throw new RuntimeException("Não consegui obter a taxa de câmbio.");
        }
    }
}
