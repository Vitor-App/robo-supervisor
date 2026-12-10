import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class CenarioHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange req) throws IOException {
        InputStream corpo = req.getRequestBody();
        String valor = new String(corpo.readAllBytes(), "UTF-8").trim();

        int numero = 0;
        try {
            numero = Integer.parseInt(valor);
        } catch (NumberFormatException e) {}

        DadosRobo.iniciarCenario(numero);

        String json = "{\"ok\": true, \"cenario\": " + DadosRobo.getCenario() + "}";

        req.getResponseHeaders().add("Content-Type", "application/json");
        byte[] bytes = json.getBytes("UTF-8");
        req.sendResponseHeaders(200, bytes.length);
        OutputStream out = req.getResponseBody();
        out.write(bytes);
        out.close();
    }
}
